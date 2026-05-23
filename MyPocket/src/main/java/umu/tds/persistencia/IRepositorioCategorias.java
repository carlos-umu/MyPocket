package umu.tds.persistencia;

import java.util.List;
import umu.tds.dominio.Categoria;

/**
 * Interfaz del Repositorio de Categorías. Gestiona la persistencia y unicidad
 * de los tipos de gasto.
 */
public interface IRepositorioCategorias {

	// ==========================================
	// GESTIÓN CRUD BÁSICA
	// ==========================================

	/** Añade una categoría al repositorio. */
	void addCategoria(Categoria categoria);

	/** Elimina una categoría del sistema. */
	void removeCategoria(Categoria categoria);

	/** Recupera el listado completo de categorías disponibles. */
	List<Categoria> getAllCategorias();

	/** Busca una categoría por su nombre (ignora mayúsculas/minúsculas). */
	Categoria buscarPorNombre(String nombre);

}