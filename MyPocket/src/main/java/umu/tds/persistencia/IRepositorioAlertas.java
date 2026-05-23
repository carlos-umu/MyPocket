package umu.tds.persistencia;

import java.util.List;
import umu.tds.dominio.Alerta;
import umu.tds.dominio.Categoria;

/**
 * Interfaz del Repositorio de Alertas. Gestiona la persistencia de las reglas
 * de control de gasto.
 */
public interface IRepositorioAlertas {

	// ==========================================
	// REGISTRO
	// ==========================================

	/** Añade una alerta ya existente al repositorio. */
	void addAlerta(Alerta alerta);

	/**
	 * FACTORIA: Instancia la estrategia, crea la alerta y la guarda. Encapsula la
	 * lógica de reflexión para instanciar el tipo de estrategia.
	 */

	// ==========================================
	// CONSULTAS (READ)
	// ==========================================

	/** Recupera el listado completo de alertas activas. */
	List<Alerta> getAllAlertas();

	Alerta buscarAlerta(double precio, Categoria categoria, String tipo);

	// ==========================================
	// ACTUALIZACIÓN Y BORRADO
	// ==========================================

	/** Actualiza el estado de la alerta (ej. marcarla como ya mostrada). */
	void updateAlerta(Alerta alertaModificada);

	/** Elimina una alerta del sistema. */
	void removeAlerta(Alerta alerta);

}
