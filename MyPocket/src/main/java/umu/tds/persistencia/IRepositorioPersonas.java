package umu.tds.persistencia;

import java.util.List;
import umu.tds.dominio.Persona;

/**
 * Interfaz del Repositorio de Personas. Gestiona la persistencia y unicidad de
 * los objetos Persona.
 */
public interface IRepositorioPersonas {

	// ==========================================
	// GESTIÓN CRUD BÁSICA
	// ==========================================

	/** Registra una nueva persona en el sistema. */
	void addPersona(Persona persona);

	/** Elimina una persona existente del sistema. */
	void removePersona(Persona persona);

	// ==========================================
	// BÚSQUEDAS GENERALES
	// ==========================================

	/** Recupera el listado completo de personas registradas. */
	List<Persona> getAllPersonas();

	/** Busca una persona por su identificador único (nombre). */
	Persona buscarPorNombre(String nombre);

}