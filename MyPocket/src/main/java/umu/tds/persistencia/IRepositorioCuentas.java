package umu.tds.persistencia;

import java.util.List;

import umu.tds.dominio.Categoria;
import umu.tds.dominio.Cuenta;
import umu.tds.dominio.CuentaCompartida;
import umu.tds.dominio.CuentaPersonal;
import umu.tds.dominio.Gasto;

/**
 * Interfaz del Repositorio de Cuentas. Abstrae la persistencia de los objetos
 * Cuenta (Personal y Compartida).
 */
public interface IRepositorioCuentas {

	// ==========================================
	// GESTIÓN CRUD BÁSICA
	// ==========================================

	/** Registra una nueva cuenta en el sistema. */
	void addCuenta(Cuenta cuenta);

	/** Elimina una cuenta existente del sistema. */
	void removeCuenta(Cuenta cuenta);

	/**
	 * Actualiza el estado de una cuenta (nuevos gastos, cambios de saldo, etc.).
	 */
	void updateCuenta(Cuenta cuenta);

	// ==========================================
	// BÚSQUEDAS GENERALES
	// ==========================================

	/** Recupera el listado completo de cuentas. */
	List<Cuenta> getAllCuentas();

	/** Busca una cuenta por su identificador único (nombre). */
	Cuenta buscarPorNombre(String nombreCuenta);

	/** Verifica si ya existe una cuenta con ese nombre (ignora mayúsculas). */
	boolean existeCuenta(String nombre);

	// ==========================================
	// FILTROS POR TIPO DE CUENTA
	// ==========================================

	/** Recupera la cuenta personal única del usuario. */
	CuentaPersonal getCuentaPersonal();

	/** Filtra y devuelve solo las cuentas compartidas. */
	List<CuentaCompartida> getCuentasCompartidas();

	// ==========================================
	// CONSULTAS SOBRE GASTOS
	// ==========================================

	/** Busca a qué cuenta pertenece un gasto específico. */
	Cuenta getCuentaDelGasto(Gasto gasto);

	/**
	 * Verifica si alguna cuenta tiene algún gasto asociado a una categoría
	 * específica. Este método es para que no se permita borrar una categoría con
	 * gastos asociados
	 */
	boolean existeGastoConCategoria(Categoria categoria);
}