package umu.tds.importacion;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import umu.tds.dominio.Categoria;
import umu.tds.dominio.Gasto;
import umu.tds.dominio.Persona;

public class ImportadorCSV implements IImportadorGastos {

	private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("M/d/yyyy H:mm");
	private static final String SEPARADOR = ",";
	private List<String> errores = new ArrayList<>();

	/*
	 * Campos relevantes CSV: Date (0), Account (1), Subcategory (3), Payer (5),
	 * Amount (6)
	 */

	@Override
	public Map<String, List<Gasto>> importarDatos(File fichero) {

		errores.clear(); // Para resetear lista de errores en cada importacion

		Map<String, List<Gasto>> gastosPorCuenta = new HashMap<>();

		try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {

			String lineaActual;
			int numeroLinea = 0;

			while ((lineaActual = br.readLine()) != null) {

				numeroLinea++;
				if (lineaActual.trim().isEmpty() || numeroLinea == 1) {
					continue;
				}

				String[] campos = lineaActual.split(SEPARADOR);

				try {
					String fechaStr = campos[0];
					String nombreCuenta = campos[1];
					String categoriaStr = campos[3];
					String pagadorStr = campos[5];
					String importeStr = campos[6];

					LocalDateTime fechaConHora = LocalDateTime.parse(fechaStr, FORMATO_FECHA);
					LocalDate fecha = fechaConHora.toLocalDate();

					double importe = Double.parseDouble(importeStr);

					Categoria categoria = new Categoria(categoriaStr);
					Persona pagador = new Persona(pagadorStr);

					Gasto gastoActual = new Gasto(importe, fecha, categoria, pagador);

					if (!gastosPorCuenta.containsKey(nombreCuenta))
						gastosPorCuenta.put(nombreCuenta, new ArrayList<>());

					gastosPorCuenta.get(nombreCuenta).add(gastoActual);

				} catch (ArrayIndexOutOfBoundsException e) {
					errores.add("Error en Línea " + numeroLinea + ": Faltan columnas. " + lineaActual);
				} catch (NumberFormatException e) {
					errores.add("Error en Línea " + numeroLinea + ": El importe no es numérico. " + campos[6]);
				} catch (DateTimeParseException e) {
					errores.add("Error en Línea " + numeroLinea
							+ ": El formato de fecha no es el esperado (M/d/yyyy HH:mm). " + campos[0]);
				} catch (IllegalArgumentException e) {
					errores.add("Error en Línea " + numeroLinea + ": Dato inválido para el modelo. " + e.getMessage());
				} catch (Exception e) {
					errores.add("Error desconocido en Línea " + numeroLinea + ": " + e.getMessage());
				}
			}

		} catch (FileNotFoundException e) {
			errores.add("Error: No se encuentra el fichero: " + fichero.getAbsolutePath());
		} catch (IOException e) {
			errores.add("Error: Fallo de lectura. " + e.getMessage());
		}

		return gastosPorCuenta;
	}

	@Override
	public List<String> getErrores() {
		return errores;
	}
}
