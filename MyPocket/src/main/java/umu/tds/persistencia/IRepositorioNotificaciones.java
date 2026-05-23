package umu.tds.persistencia;

import java.util.List;

import umu.tds.dominio.Alerta;
import umu.tds.dominio.Notificacion;

/**
 * Interfaz del Repositorio de Notificaciones. Abstrae la persistencia de los
 * objetos Notificacion.
 */
public interface IRepositorioNotificaciones {

	// ==========================================
	// GESTIÓN CRUD BÁSICA
	// ==========================================

	/** Registra una nueva notificación en el sistema. */
	void addNotificacion(Notificacion notificacion);

	/** Elimina una notificación existente del sistema. */
	void removeNotificacion(Notificacion notificacion);

	// ==========================================
	// BÚSQUEDAS GENERALES
	// ==========================================

	/** Recupera el listado completo de notificaciones. */
	List<Notificacion> getAllNotificaciones();

	// ==========================================
	// GESTIÓN ASOCIADA A ALERTAS
	// ==========================================

	/** Elimina todas las notificaciones generadas por una alerta específica. */
	void borrarPorAlerta(Alerta alerta);
}
