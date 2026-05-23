package umu.tds.dominio;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

/**
 * Entidad Categoria.
 * 
 * @JsonIdentityInfo: Hace que Jackson use "nombre" como ID para evitar
 *                    duplicados en el JSON.
 */
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "nombre")
public class Categoria {

	private String nombre;

	// Constructor vacío para Jackson
	public Categoria() {
	}

	public Categoria(String nombre) {
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	// IMPORTANTE: equals y hashCode para que las listas funcionen bien
	// y no te deje crear una categoría si ya existe.
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Categoria categoria = (Categoria) o;
		return Objects.equals(nombre.toLowerCase(), categoria.nombre.toLowerCase());
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre.toLowerCase());
	}

	@Override
	public String toString() {
		return nombre; // Para que se vea bien en el ComboBox
	}
}