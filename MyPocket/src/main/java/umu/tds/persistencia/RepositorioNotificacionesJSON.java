package umu.tds.persistencia;

import java.util.List;

import umu.tds.dominio.Alerta;
import umu.tds.dominio.Notificacion;

import java.util.ArrayList;

public class RepositorioNotificacionesJSON implements IRepositorioNotificaciones {

	private static RepositorioNotificacionesJSON instancia;
	private ServicioPersistencia servicio = ServicioPersistencia.getInstancia();

	private RepositorioNotificacionesJSON() {
	}

	public static RepositorioNotificacionesJSON getInstancia() {
		if (instancia == null)
			instancia = new RepositorioNotificacionesJSON();
		return instancia;
	}

	@Override
	public void addNotificacion(Notificacion notificacion) {
		servicio.getDatos().getNotificaciones().add(0, notificacion);
		servicio.guardarDatos();
	}

	@Override
	public void removeNotificacion(Notificacion notificacion) {
		servicio.getDatos().getNotificaciones().remove(notificacion);
		servicio.guardarDatos();
	}

	// Borra todas las notificaciones asociadas a una alerta específica de golpe
	@Override
	public void borrarPorAlerta(Alerta alerta) {
		// Usamos removeIf directamente sobre la lista del servicio
		boolean huboCambios = servicio.getDatos().getNotificaciones()
				.removeIf(n -> n.getAlerta() != null && n.getAlerta().equals(alerta));

		// Solo guardamos si realmente se borró algo
		if (huboCambios) {
			servicio.guardarDatos();
		}
	}

	@Override
	public List<Notificacion> getAllNotificaciones() {
		return new ArrayList<>(servicio.getDatos().getNotificaciones());
	}

}
