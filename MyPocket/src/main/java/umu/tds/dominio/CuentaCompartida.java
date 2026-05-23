package umu.tds.dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.google.common.base.Preconditions;

/**
 * Clase que representa una Cuenta Compartida. Hereda de 'Cuenta' porque es un
 * tipo específico de cuenta. NO es abstracta: maneja internamente los dos tipos
 * de reparto (Equitativo y Porcentaje).
 */
public class CuentaCompartida extends Cuenta {

	// Enumerado interno para definir los tipos de reparto posibles.
	public enum TipoReparto {
		EQUITATIVO, // Se divide entre todos igual
		PORCENTAJE // Se divide según un % asignado a cada uno
	}

	// --- Atributos ---
	private List<Persona> personas; // Lista de miembros de la cuenta
	private TipoReparto tipoReparto; // Estrategia de reparto elegida

	// Mapa que guarda "Persona -> Porcentaje (Double)".
	// Solo se usa si tipoReparto es PORCENTAJE.
	private Map<Persona, Double> porcentajes;

	// Mapa que almacena lo que debe cada persona
	private Map<Persona, Double> saldos;

	/**
	 * Constructor vacío necesario para Jackson (la librería que guarda en JSON).
	 * Inicializa las listas para evitar NullPointerException.
	 */
	public CuentaCompartida() {
		super(); // Llama al constructor de la clase padre (Cuenta)
		this.personas = new ArrayList<>();
		this.porcentajes = new HashMap<>();
		this.saldos = new HashMap<>();
		this.tipoReparto = TipoReparto.EQUITATIVO; // Valor por defecto
	}

	/**
	 * Constructor principal para crear una nueva cuenta.
	 * 
	 * @param nombre   El nombre de la cuenta (ej: "Viaje Fin de Curso").
	 * @param personas La lista de personas que participan.
	 * @param tipo     El tipo de reparto elegido.
	 */
	public CuentaCompartida(String nombre, List<Persona> personas, TipoReparto tipo) {
		super(nombre); // Inicializa el nombre y la lista de gastos vacía

		Preconditions.checkNotNull(tipo, "Debes elegir el tipo de reparto");
		Preconditions.checkArgument(nombre != null && !nombre.isEmpty(), "El nombre de la cuenta es obligatorio");
		Preconditions.checkArgument(personas != null && !personas.isEmpty(),
				"Debe haber al menos una persona en la cuenta");

		this.personas = personas;
		this.porcentajes = new HashMap<>();
		this.saldos = new HashMap<>();
		this.tipoReparto = tipo;

	}

	// ==========================================
	// GESTIÓN DE GASTOS (Sobreescritura)
	// ==========================================

	/**
	 * Sobrescribe el método de añadir gasto para incluir lógica específica de
	 * cuentas compartidas. Verifica que quien paga es miembro. Registra el gasto.
	 * Recalcula las deudas de todos.
	 */
	public Gasto agregarGasto(double cant, LocalDate fecha, Categoria cat, Persona pagador) {
		// Validación: No puedes pagar si no eres del grupo
		Preconditions.checkArgument(this.personas.contains(pagador), "El pagador no es miembro de esta cuenta.");

		// Llamamos al método de la clase padre crear y guardar el gasto
		Gasto nuevo = super.agregarGasto(cant, fecha, cat, pagador);

		// Recalculamos las deudas de todos
		this.calcularSaldos();

		return nuevo;
	}

	@Override
	public void modificarGasto(Gasto gasto, double cantidad, LocalDate fecha, Categoria categoria, Persona pagadoPor) {
		// No puedes pagar si no eres del grupo
		// No se comprueba que pagadoPor es null pq si no ponemos nada se queda el mismo
		// pagador
		if (!this.personas.contains(pagadoPor)) {
			throw new IllegalArgumentException("El pagador no es miembro de esta cuenta.");
		}

		// Llamamos al método de la clase padre para guardarlo en la lista
		super.modificarGasto(gasto, cantidad, fecha, categoria, pagadoPor);

		// Recalculamos las deudas de todos (los saldos de TODOS cambian)
		this.calcularSaldos();
	}

	@Override
	public void borrarGasto(Gasto gasto) {
		super.borrarGasto(gasto);
		// Cada vez que se borra un gasto, recalculamos los saldos de todos.
		this.calcularSaldos();
	}

	// ==========================================
	// LÓGICA DE SALDOS
	// ==========================================

	/**
	 * Recalcula los saldos de todos los miembros desde cero.
	 */
	public void calcularSaldos() {
		// Si no hay personas, no hacemos nada
		if (this.getPersonas() == null || this.getPersonas().isEmpty())
			return;

		// Resetear el saldo de todos a 0.0 antes de empezar
		this.saldos.clear(); // Limpiamos el mapa
		for (Persona p : this.getPersonas()) {
			this.saldos.put(p, 0.0);
		}

		// Calcular cuánto dinero se ha gastado en TOTAL en esta cuenta
		double totalGastado = getGastos().stream().mapToDouble(Gasto::getCantidad).sum();

		// Calcular cuánto ha pagado YA cada persona de su bolsillo (Aportaciones)
		Map<Persona, Double> pagadoPorCadaUno = getGastos().stream().collect(Collectors.groupingBy(Gasto::getPagadoPor, // Agrupa
																														// por
																														// quién
																														// pagó
				Collectors.summingDouble(Gasto::getCantidad) // Suma sus pagos
		));

		// Aplicar la lógica de reparto
		if (this.getTipoReparto() == TipoReparto.EQUITATIVO) {
			// --- LÓGICA EQUITATIVA ---
			// Cuota justa = Total / Nº Personas
			double cuotaPorPersona = totalGastado / this.getPersonas().size();

			for (Persona p : this.getPersonas()) {
				double loQueHaPagado = pagadoPorCadaUno.getOrDefault(p, 0.0);

				// Saldo = Lo que pagó - Lo que debería pagar
				this.saldos.put(p, loQueHaPagado - cuotaPorPersona);
			}

		} else {
			// --- LÓGICA POR PORCENTAJE ---
			for (Persona p : this.getPersonas()) {
				double loQueHaPagado = pagadoPorCadaUno.getOrDefault(p, 0.0);

				// Recuperamos su % asignado (ej. 40.0)
				double porcentaje = this.getPorcentajes().getOrDefault(p, 0.0);

				// Cuota justa = Total * (Porcentaje / 100)
				double loQueDeberiaPagar = totalGastado * (porcentaje / 100.0);

				this.saldos.put(p, loQueHaPagado - loQueDeberiaPagar);
			}
		}
	}

	// --- Getters y Setters Estándar ---

	public List<Persona> getPersonas() {
		return personas;
	}

	// NO hay setPersonas porque la lista no se debe cambiar
	public TipoReparto getTipoReparto() {
		return tipoReparto;
	}

	public Map<Persona, Double> getPorcentajes() {
		return Collections.unmodifiableMap(porcentajes);
	}

	/**
	 * Setter especial para porcentajes que incluye VALIDACIÓN. No permite guardar
	 * porcentajes si no suman 100%.
	 */
	public void setPorcentajes(Map<Persona, Double> porcentajes) {
		// Si el mapa es nulo o está vacío, lo aceptamos (es una cuenta Equitativa o
		// nueva)
		if (porcentajes == null || porcentajes.isEmpty()) {
			this.porcentajes = porcentajes;
			return;
		}

		double total = porcentajes.values().stream().mapToDouble(Double::doubleValue).sum();

		// Debe sumar 100.0 (con margen de error)
		Preconditions.checkArgument(Math.abs(total - 100.0) < 0.001,
				"Los porcentajes deben sumar 100.0. Suma actual: " + total);

		this.porcentajes = porcentajes;
	}

	// Getter para que la vista pueda pintar los saldos
	public Map<Persona, Double> getSaldos() {
		if (saldos == null || saldos.isEmpty())
			calcularSaldos(); // Lazy calc si hace falta
		return Collections.unmodifiableMap(saldos);
	}

	public Persona getPagadorDe(Gasto gasto) {
		return getPersonas().stream().filter(p -> p.getNombre().equalsIgnoreCase(gasto.getPagadoPor().getNombre()))
				.findFirst().orElse(null);
	}

	public double getSaldoDe(Persona miembro) {
		return this.getSaldos().get(miembro);
	}
}
