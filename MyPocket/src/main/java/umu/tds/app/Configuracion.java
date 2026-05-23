package umu.tds.app;

import umu.tds.controlador.ControladorLogicaNegocio;
import umu.tds.vista.SceneManager;

public abstract class Configuracion {

	private static Configuracion instancia;
	private final SceneManager sceneManager = SceneManager.getInstancia();

	/**
	 * Solo debe ser invocado desde App
	 */
	static void setInstancia(Configuracion impl) {
		Configuracion.instancia = impl;
	}

	public static Configuracion getInstancia() {
		return Configuracion.instancia;
	}

	public abstract ControladorLogicaNegocio getControladorLogicaNegocio();

	public static ControladorLogicaNegocio getControlador() {
		return getInstancia().getControladorLogicaNegocio();
	}

	public abstract String getRutaDatos();

	public SceneManager getSceneManager() {
		return sceneManager;
	}
}