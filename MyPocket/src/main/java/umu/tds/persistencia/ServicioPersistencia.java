package umu.tds.persistencia;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import umu.tds.app.Configuracion;

import java.io.File;
import java.io.IOException;

/**
 * Singleton encargado de leer/escribir el fichero JSON único.
 */
public class ServicioPersistencia {

	private static ServicioPersistencia instancia;
	private final ObjectMapper mapper;
	private final File fichero;

	// El objeto que tiene todas las listas cargadas en memoria
	private TDSGestionGastos datos;

	private ServicioPersistencia() {
		mapper = new ObjectMapper();
		mapper.enable(SerializationFeature.INDENT_OUTPUT);
		mapper.registerModule(new JavaTimeModule());
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

		String ruta = Configuracion.getInstancia().getRutaDatos();
		this.fichero = new File(ruta);

		cargarDatos();
	}

	public static ServicioPersistencia getInstancia() {
		if (instancia == null)
			instancia = new ServicioPersistencia();
		return instancia;
	}

	public TDSGestionGastos getDatos() {
		return datos;
	}

	/**
	 * Carga todo el sistema desde el JSON.
	 */
	private void cargarDatos() {
		try {
			if (fichero.exists() && fichero.length() > 0) {
				datos = mapper.readValue(fichero, TDSGestionGastos.class);
			} else {
				datos = new TDSGestionGastos();
			}
		} catch (IOException e) {
			e.printStackTrace();
			datos = new TDSGestionGastos();
		}
	}

	/**
	 * Guarda todo el sistema en el JSON.
	 */
	public void guardarDatos() {
		try {
			if (!fichero.getParentFile().exists())
				fichero.getParentFile().mkdirs();
			mapper.writeValue(fichero, datos);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
