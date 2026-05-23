package umu.tds.cli;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import com.google.common.base.Preconditions;

import umu.tds.controlador.ControladorLogicaNegocio;
import umu.tds.dominio.Categoria;
import umu.tds.dominio.CuentaCompartida;
import umu.tds.dominio.CuentaPersonal;
import umu.tds.dominio.Gasto;

/**
 * Aplicación en modo consola para gestionar gastos personales y compartidos.
 * Actúa como “vista” CLI y delega toda la lógica real al Controlador de
 * Negocio.
 */
public class ConsolaApp {

	// Fachada del negocio
	private final ControladorLogicaNegocio controlador = ControladorLogicaNegocio.getInstancia();

	// Entrada estándar para leer opciones del usuario
	private final Scanner sc = new Scanner(System.in);

	/**
	 * Punto de entrada del modo consola. HU 16: Gestionar gastos desde la línea de
	 * comandos (CLI).
	 */

	public void iniciar() {
		System.out.println("======================================");
		System.out.println("     GESTIÓN DE GASTOS (MODO CLI)");
		System.out.println("======================================");

		String opcion;
		while (true) {
			mostrarMenuPrincipal();
			try {
				opcion = leerInput();
			} catch (CancelarOperacionException e) {
				opcion = "9";
			}
			switch (opcion) {
			case "1" -> mostrarCuentaPersonal();
			case "2" -> mostrarCuentasCompartidas();
			case "3" -> registrarGastoPersonal();
			case "4" -> editarGastoPersonal();
			case "5" -> eliminarGastoPersonal();
			case "6" -> registrarGastoCompartido();
			case "7" -> editarGastoCompartido();
			case "8" -> eliminarGastoCompartido();
			case "9" -> salir();
			default -> System.out.println("Opción inválida.");
			}
		}
	}

	/**
	 * Menú principal mostrado en cada iteración.
	 */
	private void mostrarMenuPrincipal() {
		System.out.println("\n--- MENÚ PRINCIPAL ---");
		System.out.println("1. Ver cuenta personal");
		System.out.println("2. Ver cuentas compartidas");
		System.out.println("3. Añadir gasto personal");
		System.out.println("4. Editar gasto personal");
		System.out.println("5. Eliminar gasto personal");
		System.out.println("6. Añadir gasto compartido");
		System.out.println("7. Editar gasto compartido");
		System.out.println("8. Eliminar gasto compartido");
		System.out.println("9. Salir");
		System.out.print("Elige opción: ");
	}

	// =========================================================================
	// 1) VER CUENTA PERSONAL
	// =========================================================================

	private void mostrarCuentaPersonal() {
		ejecutarUnaVez(() -> {
			Preconditions.checkNotNull(controlador.getCuentaPersonal(), "La cuenta personal es null");
			CuentaPersonal cp = controlador.getCuentaPersonal();
			System.out.println("\n--- CUENTA PERSONAL ---");

			if (cp.getGastos().isEmpty()) {
				System.out.println("No hay gastos registrados.");
				return;
			}

			for (Gasto g : cp.getGastos()) {
				System.out.println(
						"- " + g.getFecha() + " | " + g.getCategoria().getNombre() + " | " + g.getCantidad() + "€");
			}
		});
	}

	// =========================================================================
	// 2) VER CUENTAS COMPARTIDAS
	// =========================================================================

	private void mostrarCuentasCompartidas() {
		ejecutarConSeguridad(() -> {
			List<CuentaCompartida> cuentas = controlador.getCuentasCompartidas();
			System.out.println("\n--- CUENTAS COMPARTIDAS ---");

			if (cuentas.isEmpty()) {
				System.out.println("No hay cuentas compartidas.");
				return;
			}

			// Mostrar todas las cuentas numeradas
			for (int i = 0; i < cuentas.size(); i++) {
				System.out.println((i + 1) + ". " + cuentas.get(i).getNombre());
			}

			System.out.print("Selecciona una cuenta: ");
			int sel = Integer.parseInt(leerInput()) - 1;

			mostrarDetallesCuentaCompartida(cuentas.get(sel));
		});
	}

	/**
	 * Muestra los miembros y los gastos de la cuenta compartida seleccionada.
	 */
	private void mostrarDetallesCuentaCompartida(CuentaCompartida c) {
		System.out.println("\n--- " + c.getNombre() + " ---");

		System.out.println("Miembros:");
		c.getSaldos().entrySet().stream()
				.forEach(p -> System.out.println(p.getKey() + " | saldo: " + p.getValue() + "€"));

		System.out.println("\nGastos:");
		if (c.getGastos().isEmpty()) {
			System.out.println("(No hay gastos registrados)");
			return;
		}

		c.getGastos().forEach(g -> System.out.println("- " + g.getFecha() + " | " + g.getCategoria().getNombre() + " | "
				+ g.getCantidad() + "€ | Pagado por: " + g.getPagadoPor().getNombre()));
	}

	// =========================================================================
	// 3) AÑADIR GASTO PERSONAL
	// =========================================================================

	private void registrarGastoPersonal() {
		ejecutarConSeguridad(() -> {
			Preconditions.checkNotNull(controlador.getCuentaPersonal(), "La cuenta personal es null");

			System.out.println("\n--- Registrar Gasto Personal ---");

			System.out.print("Cantidad (€): ");
			double cantidad = Double.parseDouble(leerInput());

			System.out.print("Fecha (YYYY-MM-DD): ");
			LocalDate fecha = LocalDate.parse(leerInput());

			List<Categoria> cats = controlador.getCategorias();
			System.out.println("Categorías disponibles:");
			for (int i = 0; i < cats.size(); i++) {
				System.out.println((i + 1) + ". " + cats.get(i).getNombre());
			}

			System.out.print("Elige categoría: ");
			Categoria cat = cats.get(Integer.parseInt(leerInput()) - 1);

			CuentaPersonal personal = controlador.getCuentaPersonal();
			controlador.registrarGasto(personal, cantidad, fecha, cat, null);
			System.out.println("Gasto añadido correctamente.");
		});
	}

	// =========================================================================
	// 4) EDITAR GASTO PERSONAL
	// =========================================================================

	private void editarGastoPersonal() {
		ejecutarConSeguridad(() -> {
			Preconditions.checkNotNull(controlador.getCuentaPersonal(), "La cuenta personal es null");

			CuentaPersonal cp = controlador.getCuentaPersonal();
			List<Gasto> gastos = cp.getGastos();

			if (gastos.isEmpty()) {
				System.out.println("No hay gastos para editar.");
				return;
			}

			System.out.println("\n--- EDITAR GASTO PERSONAL ---");

			// Mostrar lista numerada
			for (int i = 0; i < gastos.size(); i++) {
				Gasto g = gastos.get(i);
				System.out.println((i + 1) + ". " + g.getFecha() + " | " + g.getCategoria().getNombre() + " | "
						+ g.getCantidad() + "€");
			}

			System.out.print("Selecciona gasto: ");
			int sel = Integer.parseInt(leerInput()) - 1;

			Gasto g = gastos.get(sel);

			// Datos opcionales
			System.out.print("Nueva cantidad (ENTER para mantener): ");
			String cantStr = leerInput();
			double nuevaCant = cantStr.isEmpty() ? g.getCantidad() : Double.parseDouble(cantStr);

			System.out.print("Nueva fecha (YYYY-MM-DD o ENTER): ");
			String fechaStr = leerInput();
			LocalDate nuevaFecha = fechaStr.isEmpty() ? g.getFecha() : LocalDate.parse(fechaStr);

			List<Categoria> cats = controlador.getCategorias();
			System.out.println("Categorías disponibles:");
			for (int i = 0; i < cats.size(); i++) {
				System.out.println((i + 1) + ". " + cats.get(i).getNombre());
			}

			System.out.print("Nueva categoría (ENTER para mantener): ");
			String catStr = leerInput();
			Categoria nuevaCat = catStr.isEmpty() ? g.getCategoria() : cats.get(Integer.parseInt(catStr) - 1);

			// Modificar a través del controlador
			controlador.modificarGasto(g, nuevaCant, nuevaFecha, nuevaCat, null);

			System.out.println("Gasto editado correctamente.");
		});
	}

	// =========================================================================
	// 5) ELIMINAR GASTO PERSONAL
	// =========================================================================

	private void eliminarGastoPersonal() {
		ejecutarConSeguridad(() -> {
			Preconditions.checkNotNull(controlador.getCuentaPersonal(), "La cuenta personal es null");

			CuentaPersonal cp = controlador.getCuentaPersonal();
			List<Gasto> gastos = cp.getGastos();

			if (gastos.isEmpty()) {
				System.out.println("No hay gastos para eliminar.");
				return;
			}

			System.out.println("\n--- ELIMINAR GASTO PERSONAL ---");

			for (int i = 0; i < gastos.size(); i++) {
				Gasto g = gastos.get(i);
				System.out.println((i + 1) + ". " + g.getFecha() + " | " + g.getCategoria().getNombre() + " | "
						+ g.getCantidad() + "€");
			}

			System.out.print("Selecciona gasto a eliminar: ");
			int sel = Integer.parseInt(leerInput()) - 1;

			controlador.borrarGasto(gastos.get(sel));
			System.out.println("Gasto eliminado correctamente.");
		});
	}

	// =========================================================================
	// 6) AÑADIR GASTO COMPARTIDO
	// =========================================================================

	private void registrarGastoCompartido() {
		ejecutarConSeguridad(() -> {
			List<CuentaCompartida> cuentas = controlador.getCuentasCompartidas();

			if (cuentas.isEmpty()) {
				System.out.println("No hay cuentas compartidas.");
				return;
			}

			System.out.println("\n--- Añadir Gasto Compartido ---");

			for (int i = 0; i < cuentas.size(); i++) {
				System.out.println((i + 1) + ". " + cuentas.get(i).getNombre());
			}

			System.out.print("Selecciona cuenta: ");
			int sel = Integer.parseInt(leerInput()) - 1;

			CuentaCompartida cuenta = cuentas.get(sel);

			System.out.print("Cantidad (€): ");
			double cantidad = Double.parseDouble(leerInput());

			System.out.print("Fecha (YYYY-MM-DD): ");
			LocalDate fecha = LocalDate.parse(leerInput());

			List<Categoria> cats = controlador.getCategorias();
			System.out.println("Categorías disponibles:");

			for (int i = 0; i < cats.size(); i++) {
				System.out.println((i + 1) + ". " + cats.get(i).getNombre());
			}

			System.out.print("Elige categoría: ");
			Categoria cat = cats.get(Integer.parseInt(leerInput()) - 1);

			// Selección del pagador
			System.out.println("Miembros de la cuenta:");
			for (int i = 0; i < cuenta.getPersonas().size(); i++) {
				System.out.println((i + 1) + ". " + cuenta.getPersonas().get(i).getNombre());
			}

			System.out.print("Persona que paga: ");
			int pagSel = Integer.parseInt(leerInput()) - 1;

			controlador.registrarGasto(cuenta, cantidad, fecha, cat, cuenta.getPersonas().get(pagSel));

			System.out.println("Gasto registrado correctamente.");
		});
	}

	// =========================================================================
	// 7) EDITAR GASTO COMPARTIDO
	// =========================================================================

	private void editarGastoCompartido() {
		ejecutarConSeguridad(() -> {

			List<CuentaCompartida> cuentas = controlador.getCuentasCompartidas();

			if (cuentas.isEmpty()) {
				System.out.println("No hay cuentas compartidas.");
				return;
			}

			System.out.println("\n--- Editar Gasto Compartido ---");

			for (int i = 0; i < cuentas.size(); i++) {
				System.out.println((i + 1) + ". " + cuentas.get(i).getNombre());
			}

			System.out.print("Selecciona cuenta: ");
			int sel = Integer.parseInt(leerInput()) - 1;

			CuentaCompartida cuenta = cuentas.get(sel);

			if (cuenta.getGastos().isEmpty()) {
				System.out.println("La cuenta no tiene gastos.");
				return;
			}

			System.out.println("Gastos actuales:");
			for (int i = 0; i < cuenta.getGastos().size(); i++) {
				Gasto g = cuenta.getGastos().get(i);
				System.out.println((i + 1) + ". " + g.getFecha() + " | " + g.getCategoria().getNombre() + " | "
						+ g.getCantidad() + "€ | Pagado por: " + g.getPagadoPor().getNombre());
			}

			System.out.print("Selecciona gasto a editar: ");
			Gasto g = cuenta.getGastos().get(Integer.parseInt(leerInput()) - 1);

			System.out.print("Nueva cantidad (ENTER para mantener): ");
			String cStr = leerInput();
			Double cantidad = cStr.isEmpty() ? -1 : Double.parseDouble(cStr);

			System.out.print("Nueva fecha (ENTER para mantener): ");
			String fStr = leerInput();
			LocalDate fecha = fStr.isEmpty() ? null : LocalDate.parse(fStr);

			List<Categoria> cats = controlador.getCategorias();
			System.out.println("Categorías disponibles:");

			for (int i = 0; i < cats.size(); i++) {
				System.out.println((i + 1) + ". " + cats.get(i).getNombre());
			}

			System.out.print("Nueva categoría (ENTER para mantener): ");
			String catStr = leerInput();
			Categoria cat = catStr.isEmpty() ? null : cats.get(Integer.parseInt(catStr) - 1);

			// Pagador nuevo
			System.out.println("Nuevo pagador (ENTER para mantener):");
			for (int i = 0; i < cuenta.getPersonas().size(); i++) {
				System.out.println((i + 1) + ". " + cuenta.getPersonas().get(i).getNombre());
			}

			String pagStr = leerInput();
			var pagador = pagStr.isEmpty() ? null : cuenta.getPersonas().get(Integer.parseInt(pagStr) - 1);

			controlador.modificarGasto(g, cantidad, fecha, cat, pagador);

			System.out.println("Gasto editado correctamente.");
		});
	}

	// =========================================================================
	// 8) ELIMINAR GASTO COMPARTIDO
	// =========================================================================

	private void eliminarGastoCompartido() {
		ejecutarConSeguridad(() -> {
			List<CuentaCompartida> cuentas = controlador.getCuentasCompartidas();

			if (cuentas.isEmpty()) {
				System.out.println("No hay cuentas compartidas.");
				return;
			}

			System.out.println("\n--- Eliminar Gasto Compartido ---");

			for (int i = 0; i < cuentas.size(); i++) {
				System.out.println((i + 1) + ". " + cuentas.get(i).getNombre());
			}

			System.out.print("Selecciona cuenta: ");
			int sel = Integer.parseInt(leerInput()) - 1;

			CuentaCompartida cuenta = cuentas.get(sel);

			if (cuenta.getGastos().isEmpty()) {
				System.out.println("La cuenta no tiene gastos.");
				return;
			}

			System.out.println("Gastos actuales:");
			for (int i = 0; i < cuenta.getGastos().size(); i++) {
				Gasto g = cuenta.getGastos().get(i);
				System.out.println((i + 1) + ". " + g.getFecha() + " | " + g.getCategoria().getNombre() + " | "
						+ g.getCantidad() + "€ | Pagado por: " + g.getPagadoPor().getNombre());
			}

			System.out.print("Selecciona gasto a eliminar: ");
			Gasto g = cuenta.getGastos().get(Integer.parseInt(leerInput()) - 1);

			controlador.borrarGasto(g);

			System.out.println("Gasto eliminado correctamente.");
		});
	}

	// =========================================================================
	// 9) SALIR
	// =========================================================================

	private void salir() {
		System.out.println("Cerrando aplicación...");
		System.exit(0);
	}

	@FunctionalInterface
	interface AccionSegura {
		void ejecutar() throws Exception;
	}

	private void ejecutarConSeguridad(AccionSegura accion) {
		boolean exito = false;
		while (!exito) {
			try {
				accion.ejecutar();
				exito = true;
			} catch (CancelarOperacionException e) {
				System.out.println("Operación cancelada.");
				return; // Salimos del bucle y del método
			} catch (DateTimeParseException e) {
				System.out.println("Error: Formato de fecha inválido (usa YYYY-MM-DD).");
			} catch (NumberFormatException e) {
				System.out.println("Error: Se esperaba un número.");
			} catch (IllegalArgumentException e) {
				System.out.println("Error de validación: " + e.getMessage());
			} catch (IndexOutOfBoundsException e) {
				System.out.println("Error: índice fuera de rango");
			} catch (NoSuchElementException | IllegalStateException e) {
				System.out.println("Error: entrada incorrecta");
				return; // En caso de error grave de Scanner, mejor salir del bucle
			} catch (Exception e) {
				System.out.println("Error inesperado: " + e.getMessage());
				return; // Evitamos bucles infinitos en errores desconocidos
			}

			if (!exito) {
				System.out.println("Escribe 'salir' para cancelar o intenta de nuevo.");
			}
		}
	}

	// Este método ejecuta la acción una sola vez y maneja los errores.
	private void ejecutarUnaVez(AccionSegura accion) {
		try {
			accion.ejecutar();
		} catch (CancelarOperacionException e) {
			System.out.println("Operación cancelada.");
		} catch (Exception e) {
			System.out.println("Error al mostrar datos: " + e.getMessage());
		}
	}

	private static class CancelarOperacionException extends RuntimeException {
		private static final long serialVersionUID = 1L;
	}

	private String leerInput() {
		String entrada = sc.nextLine().trim();
		if (entrada.equalsIgnoreCase("salir")) {
			throw new CancelarOperacionException();
		}
		return entrada;
	}
}
