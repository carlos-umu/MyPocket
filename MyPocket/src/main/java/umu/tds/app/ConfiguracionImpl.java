package umu.tds.app;

import umu.tds.controlador.ControladorLogicaNegocio;
import umu.tds.persistencia.IRepositorioAlertas;
import umu.tds.persistencia.IRepositorioCategorias;
import umu.tds.persistencia.IRepositorioCuentas;
import umu.tds.persistencia.IRepositorioNotificaciones;
import umu.tds.persistencia.IRepositorioPersonas;
import umu.tds.persistencia.RepositorioAlertasJSON;
import umu.tds.persistencia.RepositorioCategoriasJSON;
import umu.tds.persistencia.RepositorioCuentasJSON;
import umu.tds.persistencia.RepositorioNotificacionesJSON;
import umu.tds.persistencia.RepositorioPersonasJSON;

public class ConfiguracionImpl extends Configuracion {

	private static final String FORMATO_IMPORTACION = "CSV";
	private ControladorLogicaNegocio controlador;

	public ConfiguracionImpl() {
	}

	@Override
	public ControladorLogicaNegocio getControladorLogicaNegocio() {
		if (controlador == null) {
			IRepositorioCuentas repoCuentas = RepositorioCuentasJSON.getInstancia();
			IRepositorioCategorias repoCats = RepositorioCategoriasJSON.getInstancia();
			IRepositorioAlertas repoAlertas = RepositorioAlertasJSON.getInstancia();
			IRepositorioNotificaciones repoNotis = RepositorioNotificacionesJSON.getInstancia();
			IRepositorioPersonas repoPersonas = RepositorioPersonasJSON.getInstancia();
			controlador = new ControladorLogicaNegocio(repoCuentas, repoCats, repoAlertas, repoNotis, repoPersonas,
					FORMATO_IMPORTACION);
		}
		return controlador;
	}

	@Override
	public String getRutaDatos() {
		return "datos/datos_globales.json";
	}

}
