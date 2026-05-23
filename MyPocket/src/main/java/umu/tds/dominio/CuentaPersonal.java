package umu.tds.dominio;

/**
 * Implementación concreta de una Cuenta para gastos personales. Hereda de la
 * clase abstracta Cuenta.
 *
 */
public class CuentaPersonal extends Cuenta {

	/**
	 * Constructor vacío necesario para la persistencia con Jackson. Establece un
	 * nombre por defecto si no se proporciona.
	 */
	public CuentaPersonal() {
		super();
		if (getNombre() == null) {
			setNombre("Personal");
		}
	}

	/**
	 * Constructor con nombre.
	 * 
	 * @param nombre El nombre de la cuenta (ej. "Personal").
	 */
	public CuentaPersonal(String nombre) {
		super(nombre);
	}

	// No necesita sobrescribir 'agregarGasto', 'borrarGasto' o 'modificarGasto'
	// porque la gestión de la lista de gastos ya la hace la clase padre 'Cuenta'
	// y no hay saldos compartidos que recalcular.
}
