package umu.tds.persistencia;

import java.util.ArrayList;
import java.util.List;

import umu.tds.dominio.*;

/**
 * Clase contenedora para guardar TODAS las listas en un solo JSON.
 */
public class TDSGestionGastos {

	private List<Categoria> categorias;
	private List<Cuenta> cuentas;
	private List<Alerta> alertas;
	private List<Notificacion> notificaciones;
	private List<Persona> personas;

	public TDSGestionGastos() {
		this.cuentas = new ArrayList<>();
		this.categorias = new ArrayList<>();
		this.alertas = new ArrayList<>();
		this.notificaciones = new ArrayList<>();
		this.personas = new ArrayList<>();
	}

	// Getters para Jackson
	public List<Cuenta> getCuentas() {
		return cuentas;
	}

	public void setCuentas(List<Cuenta> cuentas) {
		this.cuentas = cuentas;
	}

	public List<Categoria> getCategorias() {
		return categorias;
	}

	public void setCategorias(List<Categoria> categorias) {
		this.categorias = categorias;
	}

	public List<Alerta> getAlertas() {
		return alertas;
	}

	public void setAlertas(List<Alerta> alertas) {
		this.alertas = alertas;
	}

	public List<Notificacion> getNotificaciones() {
		return notificaciones;
	}

	public void setNotificaciones(List<Notificacion> notificaciones) {
		this.notificaciones = notificaciones;
	}

	public List<Persona> getPersonas() {
		return personas;
	}

	public void setPersonas(List<Persona> personas) {
		this.personas = personas;
	}
}
