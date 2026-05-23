package umu.tds.dominio;

import java.util.Objects;

/**
 * Entidad que representa a una persona o miembro de una CuentaCompartida.
 * Almacena su nombre y su saldo actual en dicha cuenta.
 */
public class Persona {

	private String nombre;

	/**
	 * Constructor vacío necesario para la persistencia con Jackson.
	 */
	public Persona() {
	}

	/**
	 * Constructor principal. Inicializa el saldo a 0.0.
	 * 
	 * @param nombre El nombre de la persona.
	 */
	public Persona(String nombre) {
		this.nombre = nombre;
	}

	// --- Getters y Setters ---

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	// --- Métodos de utilidad ---

	/**
	 * Dos personas son iguales si tienen el mismo nombre. Esto es importante para
	 * que los Maps y Listas funcionen bien (ej. para encontrar a la persona en el
	 * mapa de porcentajes).
	 */
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Persona persona = (Persona) o;
		if (this.nombre == null) {
			return persona.nombre == null;
		}
		return this.nombre.equalsIgnoreCase(persona.nombre);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre != null ? nombre.toLowerCase() : null);
	}

	/**
	 * Devuelve el nombre para mostrarlo correctamente en los ComboBox de la GUI.
	 */
	@Override
	public String toString() {
		return nombre;
	}
}
