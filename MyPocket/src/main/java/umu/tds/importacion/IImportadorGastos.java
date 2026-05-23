package umu.tds.importacion;

import java.io.File;
import java.util.List;
import java.util.Map;

import umu.tds.dominio.Gasto;

/**
 * Interfaz que define el contrato para cualquier sistema de importación. La
 * aplicación principal solo interactúa con esta interfaz.
 */

public interface IImportadorGastos {
	/**
	 * Importa gastos agrupados por el nombre de la cuenta.
	 * 
	 * @param archivo Archivo a importar.
	 * @return Un Mapa donde la CLAVE es el nombre de la cuenta (String) y el VALOR
	 *         es la lista de gastos asociados.
	 */
	public Map<String, List<Gasto>> importarDatos(File fichero);

	/**
	 * @return una lista con los errores de una importación.
	 */
	public List<String> getErrores();
}
