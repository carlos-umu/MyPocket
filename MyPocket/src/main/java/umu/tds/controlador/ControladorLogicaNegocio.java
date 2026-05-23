package umu.tds.controlador;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.google.common.base.Preconditions;

import umu.tds.app.Configuracion;
import umu.tds.dominio.Alerta;
import umu.tds.dominio.Categoria;
import umu.tds.dominio.Cuenta;
import umu.tds.dominio.CuentaCompartida;
import umu.tds.dominio.CuentaPersonal;
import umu.tds.dominio.Gasto;
import umu.tds.dominio.Notificacion;
import umu.tds.dominio.Persona;
import umu.tds.estrategia.IEstrategiaTemporal;
import umu.tds.filtros.FiltroCategoria;
import umu.tds.filtros.FiltroFechas;
import umu.tds.filtros.FiltroNombre;
import umu.tds.filtros.IFiltro;
import umu.tds.importacion.FactoriaImportadores;
import umu.tds.importacion.IImportadorGastos;
import umu.tds.persistencia.IRepositorioAlertas;
import umu.tds.persistencia.IRepositorioCategorias;
import umu.tds.persistencia.IRepositorioCuentas;
import umu.tds.persistencia.IRepositorioNotificaciones;
import umu.tds.persistencia.IRepositorioPersonas;

/**
 * Controlador de Negocio (Patrón Singleton y Fachada). Coordina las
 * interacciones entre la Vista, el Modelo (Usuario) y la Persistencia.
 */
public class ControladorLogicaNegocio {

	private static final String RUTA_ALERTA = "umu.tds.estrategia.Estrategia";
	private static final String NOMBRE_CUENTA_PERSONAL = "Personal";
	private static final List<String> CATEGORIAS_POR_DEFECTO = List.of("Alimentación", "Transporte", "Entretenimiento");

	// --- REPOSITORIOS (Usamos las Interfaces para desacoplar) ---
	private IRepositorioCuentas repoCuentas;
	private IRepositorioCategorias repoCategorias;
	private IRepositorioAlertas repoAlertas;
	private IRepositorioNotificaciones repoNotificaciones;
	private IRepositorioPersonas repoPersonas;

	private String formatoImportacion;

	/**
	 * Constructor privado (Singleton). Inicializa el repositorio y carga el
	 * usuario.
	 */
	public ControladorLogicaNegocio(IRepositorioCuentas repoCuentas, IRepositorioCategorias repoCategorias,
			IRepositorioAlertas repoAlertas, IRepositorioNotificaciones repoNotificaciones,
			IRepositorioPersonas repoPersonas, String formatoImportacion) {
		// Inicializar Repositorios
		this.repoCuentas = repoCuentas;
		this.repoCategorias = repoCategorias;
		this.repoAlertas = repoAlertas;
		this.repoNotificaciones = repoNotificaciones;
		this.repoPersonas = repoPersonas;
		this.formatoImportacion = formatoImportacion;
		inicializarDatosPorDefecto();
	}

	private void inicializarDatosPorDefecto() {
		if (repoCuentas.getCuentaPersonal() == null) {
			CuentaPersonal personal = new CuentaPersonal(NOMBRE_CUENTA_PERSONAL);
			repoCuentas.addCuenta(personal);
		}

		CATEGORIAS_POR_DEFECTO.stream().forEach(c -> registrarOObtenerCategoria(c));
	}

	public static ControladorLogicaNegocio getInstancia() {
		return Configuracion.getControlador();
	}

	// ==========================================================
	// GESTIÓN DE GASTOS
	// ==========================================================

	/**
	 * HU 1 y 6: Registra un gasto (personal o compartido).
	 */
	public void registrarGasto(Cuenta cuenta, double cantidad, LocalDate fecha, Categoria categoria, Persona pagador) {

		Preconditions.checkNotNull(cuenta, "Cuenta null al registrar un gasto");
		Preconditions.checkArgument(cantidad > 0, "La cantidad debe ser positiva.");

		cuenta.agregarGasto(cantidad, fecha, categoria, pagador);
		repoCuentas.updateCuenta(cuenta);

		verificarAlertas();
	}

	public void registrarGastoPersonal(double cant, LocalDate fecha, Categoria cat) {
		registrarGasto(getCuentaPersonal(), cant, fecha, cat, null);
	}

	/**
	 * HU 3 y 7: Editar un gasto existente (personal o compartido).
	 */
	public void modificarGasto(Gasto gasto, double nuevaCantidad, LocalDate nuevaFecha, Categoria nuevaCategoria,
			Persona nuevoPagador) {

		Cuenta cuenta = getCuentaDelGasto(gasto);
		Preconditions.checkNotNull(cuenta, "Cuenta null al modificar un gasto compartido");
		Preconditions.checkArgument(nuevaCantidad > 0, "La cantidad debe ser positiva.");

		cuenta.modificarGasto(gasto, nuevaCantidad, nuevaFecha, nuevaCategoria, nuevoPagador);
		repoCuentas.updateCuenta(cuenta);

		if (cuenta.equals(getCuentaPersonal()))
			verificarAlertas();
	}

	/**
	 * HU 4 y 8: Borrar un gasto existente (personal o compartido).
	 */
	public void borrarGasto(Gasto gasto) {
		Cuenta cuenta = getCuentaDelGasto(gasto);
		Preconditions.checkNotNull(cuenta, "Cuenta null al eliminar un gasto");

		cuenta.borrarGasto(gasto);
		repoCuentas.updateCuenta(cuenta);

		if (cuenta.equals(getCuentaPersonal())) // Para actualizar alertas
			verificarAlertas();
	}

	/**
	 * HU 9: Filtrar gastos por categorias o rango de fechas.
	 */
	public List<Gasto> filtrarGastos(Cuenta cuenta, Categoria categoria, LocalDate fechaInicio, LocalDate fechaFin,
			String nombreBuscado) {

		List<IFiltro> listaFiltros = new ArrayList<>();

		// Instanciar filtros concretos
		IFiltro filtroCat = new FiltroCategoria(categoria);
		IFiltro filtroFechas = new FiltroFechas(fechaInicio, fechaFin);
		IFiltro filtroNombre = new FiltroNombre(nombreBuscado);

		Collections.addAll(listaFiltros, filtroCat, filtroFechas, filtroNombre);
		// Realizar filtrado
		return cuenta.filtrarGastos(listaFiltros);
	}

	public List<Gasto> filtrarGastosPersonales(Categoria categoria, LocalDate fechaInicio, LocalDate fechaFin,
			String nombreBuscado) {
		return filtrarGastos(repoCuentas.getCuentaPersonal(), categoria, fechaInicio, fechaFin, nombreBuscado);
	}

	// ==========================================================
	// GESTIÓN DE CUENTAS
	// ==========================================================

	public CuentaPersonal getCuentaPersonal() {
		return repoCuentas.getCuentaPersonal();
	}

	public List<CuentaCompartida> getCuentasCompartidas() {
		return repoCuentas.getCuentasCompartidas();
	}

	/**
	 * HU 5: Crear cuenta de gastos compartida (reparto equitativo o personalizado).
	 */

	public void crearCuenta(String nombreCuenta, List<String> listaNombres, Map<String, Double> porcentajes) {
		Preconditions.checkArgument(!repoCuentas.existeCuenta(nombreCuenta), "Ya existe una cuenta con ese nombre");

		Cuenta creada;

		if (porcentajes == null || porcentajes.isEmpty()) {
			creada = crearCuentaEquitativa(nombreCuenta, listaNombres);
		} else {
			creada = crearCuentaPorcentaje(nombreCuenta, listaNombres, porcentajes);
		}

		repoCuentas.addCuenta(creada);
	}

	public CuentaCompartida crearCuentaEquitativa(String nombre, List<String> nombresPersonas) {

		List<Persona> miembros = convertirStringsAPersonas(nombresPersonas);

		return new CuentaCompartida(nombre, miembros, CuentaCompartida.TipoReparto.EQUITATIVO);
	}

	public CuentaCompartida crearCuentaPorcentaje(String nombre, List<String> nombresPersonas,
			Map<String, Double> porcentajes) {

		List<Persona> miembros = convertirStringsAPersonas(nombresPersonas);
		Map<Persona, Double> porcentajesPorPersona = convertirMapa(miembros, porcentajes);

		CuentaCompartida cuenta = new CuentaCompartida(nombre, miembros, CuentaCompartida.TipoReparto.PORCENTAJE);
		cuenta.setPorcentajes(porcentajesPorPersona); // Esto valida que sumen 100

		return cuenta;
	}

	// ==========================================================
	// GESTIÓN DE CATEGORÍAS
	// ==========================================================

	public List<Categoria> getCategorias() {
		return repoCategorias.getAllCategorias();
	}

	/**
	 * HU 2: Crear una nueva categoría de gasto.
	 */
	public void crearCategoria(String nombre) {
		Preconditions.checkNotNull(nombre, "El nombre de la categoría no puede ser nulo.");
		Preconditions.checkArgument(!nombre.trim().isEmpty(), "El nombre de la categoría no puede estar vacío.");
		Preconditions.checkArgument(repoCategorias.buscarPorNombre(nombre) == null, "La categoría ya existe.");

		registrarOObtenerCategoria(nombre);
	}

	public void borrarCategoria(Categoria categoria) {
		Preconditions.checkArgument(!CATEGORIAS_POR_DEFECTO.contains(categoria.getNombre()),
				"No se pueden borrar las categorías predeterminadas.");
		Preconditions.checkArgument(!repoCuentas.existeGastoConCategoria(categoria),
				"No se puede borrar una categoría que tiene gastos asociados.");

		repoCategorias.removeCategoria(categoria);
	}

	// ==========================================================
	// GESTIÓN DE ALERTAS Y NOTIFICACIONES
	// ==========================================================

	/**
	 * HU 12: Establecer límites de gasto.
	 */
	public void crearAlerta(double limite, Categoria categoria, String nombreClaseAlerta)
			throws RuntimeException, IllegalArgumentException {
		// Si categoria es null es una alerta general
		Preconditions.checkArgument(limite > 0, "El límite debe ser positivo.");

		IEstrategiaTemporal tipoAlerta = instanciarEstrategia(nombreClaseAlerta);
		Preconditions.checkArgument(repoAlertas.buscarAlerta(limite, categoria, nombreClaseAlerta) == null,
				"Ya existe la alerta");

		Alerta nuevaAlerta = new Alerta(limite, categoria, tipoAlerta);
		repoAlertas.addAlerta(nuevaAlerta);

		verificarAlertas();
	}

	// Método auxiliar para crear un tipo de alerta concreto mediante introspección
	private IEstrategiaTemporal instanciarEstrategia(String nombreAlerta) {
		try {
			String rutaCompleta = RUTA_ALERTA + nombreAlerta;
			return (IEstrategiaTemporal) Class.forName(rutaCompleta).getDeclaredConstructor().newInstance();
		} catch (Exception e) {
			throw new RuntimeException("Error creando alerta: " + nombreAlerta, e);
		}
	}

	public void borrarAlerta(Alerta alerta) {
		Preconditions.checkNotNull(alerta, "Selecciona una alerta para eliminarla.");

		// Si borro una alerta, borro todas sus notificaciones
		repoNotificaciones.borrarPorAlerta(alerta);

		repoAlertas.removeAlerta(alerta);
	}

	/**
	 * HU 13: Recibir notificaciones de alerta.
	 */

	private void verificarAlertas() {
		Preconditions.checkNotNull(getCuentaPersonal(), "Cuenta personal es null");

		// Obtener lista plana de TODOS los gastos de la cuenta personal
		List<Gasto> gastosPersonales = getGastosPersonales();

		// Comprobar cada alerta
		for (Alerta alerta : repoAlertas.getAllAlertas()) {

			if (alerta.superaLimite(gastosPersonales)) {

				if (!alerta.isMostrada()) {
					alerta.setMostrada(true);
					repoAlertas.updateAlerta(alerta);

					// Crear notificación
					Notificacion notif = new Notificacion(alerta, NOMBRE_CUENTA_PERSONAL);
					repoNotificaciones.addNotificacion(notif);
				}

			} else if (alerta.isMostrada()) {
				// Si estaba mostrada pero ya no nos pasamos -> borramos notificación
				repoNotificaciones.borrarPorAlerta(alerta);

				alerta.setMostrada(false);
				repoAlertas.updateAlerta(alerta);
			}

		}

	}

	public List<Alerta> getAlertas() {
		return repoAlertas.getAllAlertas();
	}

	public List<Notificacion> getNotificaciones() {
		return repoNotificaciones.getAllNotificaciones();
	}

	public List<String> getNombresPeriodosDisponibles() {
		return List.of("Semanal", "Mensual");
	}

	// ==========================================
	// MÉTODOS DE IMPORTACIÓN DE DATOS EXTERNOS
	// ==========================================

	/**
	 * HU 15: Importar gastos desde fuentes externas.
	 */

	public List<String> procesarImportacion(File fichero) throws RuntimeException {
		// El adaptador lee el fichero
		IImportadorGastos importador = FactoriaImportadores.getInstancia().crearImportador(formatoImportacion);

		Map<String, List<Gasto>> gastosPorCuenta = importador.importarDatos(fichero);

		// El controlador hace la lógica de negocio
		for (String nombreCuenta : gastosPorCuenta.keySet()) {
			List<Gasto> gastosAImportar = gastosPorCuenta.get(nombreCuenta);

			if (nombreCuenta.equalsIgnoreCase("Personal")) {
				importarGastosPersonales(gastosAImportar);
			} else {
				importarGastosCompartidos(nombreCuenta, gastosAImportar);
			}
		}

		return importador.getErrores();

	}

	// ==========================================
	// MÉTODOS AUXILIARES PRIVADOS
	// ==========================================

	private Categoria registrarOObtenerCategoria(String categoria) {

		Categoria encontrada = repoCategorias.buscarPorNombre(categoria);

		if (encontrada != null) {
			return encontrada;
		}

		Categoria nueva = new Categoria(categoria);
		repoCategorias.addCategoria(nueva);
		return nueva;
	}

	private Persona registrarOObtenerPersona(String nombre) {
		Persona encontrada = repoPersonas.buscarPorNombre(nombre);

		if (encontrada != null) {
			return encontrada;
		}

		Persona nueva = new Persona(nombre);
		repoPersonas.addPersona(nueva);
		return nueva;
	}

	private List<String> extraerMiembros(List<Gasto> gastos) {
		return gastos.stream().map(g -> g.getPagadoPor().getNombre()).distinct().collect(Collectors.toList());

	}

	private List<Persona> convertirStringsAPersonas(List<String> nombres) {
		return nombres.stream().map(n -> registrarOObtenerPersona(n)).collect(Collectors.toList());
	}

	private Map<Persona, Double> convertirMapa(List<Persona> miembros, Map<String, Double> mapa) {
		return miembros.stream().collect(Collectors.toMap(persona -> persona, // La Clave es el objeto Persona
				persona -> {
					// El Valor lo buscamos en el mapa original usando el nombre
					// Usamos getOrDefault por seguridad, aunque la validación debería haber
					// ocurrido antes
					return mapa.getOrDefault(persona.getNombre(), 0.0);
				}));

	}

	public double consultarSaldo(CuentaCompartida cuenta, Persona miembro) {
		Preconditions.checkNotNull(cuenta, "La cuenta no puede ser nula");
		Preconditions.checkNotNull(miembro, "El miembro no puede ser nulo");

		return cuenta.getSaldoDe(miembro);
	}

	public List<Gasto> getGastosPersonales() {
		Cuenta cp = getCuentaPersonal();
		Preconditions.checkNotNull(cp);
		return cp.getGastos();
	}

	private void importarGastosPersonales(List<Gasto> gastos) {
		Preconditions.checkNotNull(getCuentaPersonal(), "La cuenta personal es null");
		gastos.stream().forEach(g -> {
			Categoria categoria = registrarOObtenerCategoria(g.getCategoria().getNombre());
			registrarGastoPersonal(g.getCantidad(), g.getFecha(), categoria);
		});
	}

	private void importarGastosCompartidos(String nombreCuenta, List<Gasto> gastos) {
		// Obtener la cuenta o crearla si no existe
		CuentaCompartida cuenta = resolverCuentaCompartida(nombreCuenta, gastos);

		// final necesario para lambda
		final CuentaCompartida cuentaFinal = cuenta;

		gastos.stream().forEach(g -> {
			Persona pagadorReal = cuentaFinal.getPagadorDe(g);

			if (pagadorReal != null) {
				Categoria categoria = registrarOObtenerCategoria(g.getCategoria().getNombre());
				registrarGasto(cuentaFinal, g.getCantidad(), g.getFecha(), categoria, pagadorReal);
			}
		});
	}

	private CuentaCompartida resolverCuentaCompartida(String nombre, List<Gasto> gastos) {
		// Buscamos en el repositorio
		Cuenta cuentaExistente = repoCuentas.buscarPorNombre(nombre);

		if (cuentaExistente != null && cuentaExistente instanceof CuentaCompartida)
			return (CuentaCompartida) cuentaExistente;

		// Si no existe, extraemos los miembros del fichero y la creamos (asumimos que
		// es equitativa)
		List<String> nombresMiembros = extraerMiembros(gastos);

		CuentaCompartida nueva = crearCuentaEquitativa(nombre, nombresMiembros);
		repoCuentas.addCuenta(nueva);

		return nueva;
	}

	private Cuenta getCuentaDelGasto(Gasto gasto) {
		return repoCuentas.getCuentaDelGasto(gasto);
	}

	// Para graficos
	public Map<String, Double> getEstadisticasPorCategoria(Cuenta cuenta) {
		Preconditions.checkNotNull(cuenta, "La cuenta no puede ser nula");
		return cuenta.getEstadisticasPorCategoria();
	}

	public IRepositorioCuentas getRepoCuentas() {
		return repoCuentas;
	}

	public IRepositorioCategorias getRepoCategorias() {
		return repoCategorias;
	}

	public IRepositorioAlertas getRepoAlertas() {
		return repoAlertas;
	}

	public IRepositorioNotificaciones getRepoNotificaciones() {
		return repoNotificaciones;
	}

}
