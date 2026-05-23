package umu.tds.dominio;

import java.time.LocalDate;
import java.time.temporal.IsoFields;
import java.util.Objects;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.google.common.base.Preconditions;

/**
 * Entidad que representa un gasto o transacción.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Gasto {

	private UUID id; // Identificador único del gasto para que al editarlo, si hay 2 iguales no edite
						// otro
	private double cantidad;
	private LocalDate fecha;
	private Categoria categoria;

	// Opcional: Solo se usa en Cuentas Compartidas para saber quién pagó.
	// En una Cuenta Personal, este campo será null.
	private Persona pagadoPor;

	/**
	 * Constructor vacío necesario para la carga desde JSON (Jackson). Si Jackson
	 * carga un gasto sin ID, le generamos uno.
	 */
	public Gasto() {
		if (this.id == null) {
			this.id = UUID.randomUUID();
		}
	}

	/**
	 * Constructor para crear un nuevo gasto.
	 * 
	 * @param cantidad  El importe.
	 * @param fecha     La fecha del gasto.
	 * @param categoria La categoría asignada.
	 */
	public Gasto(double cantidad, LocalDate fecha, Categoria categoria, Persona pagador) {
		Preconditions.checkNotNull(fecha, "La fecha no puede ser null");
		Preconditions.checkNotNull(categoria, "La categoria no puede ser null");
		Preconditions.checkArgument(cantidad > 0.0, "La cantidad debe ser positiva");

		this.id = UUID.randomUUID(); // Siempre un ID nuevo
		this.cantidad = cantidad;
		this.fecha = fecha;
		this.categoria = categoria;
		this.pagadoPor = pagador;
	}

	public boolean esDeCategoria(Categoria categoria) {
		if (categoria == null)
			return false;
		return this.categoria.equals(categoria);
	}

	// --- Getters y Setters ---

	public UUID getId() {
		// Si el JSON cargado no tenía id, lo generamos aquí:
		if (id == null) {
			id = UUID.randomUUID();
		}
		return id;
	}

	public void setId(UUID id) {
		// Setter necesario para Jackson
		this.id = id;
	}

	public double getCantidad() {
		return cantidad;
	}

	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Persona getPagadoPor() {
		return pagadoPor;
	}

	public void setPagadoPor(Persona pagadoPor) {
		this.pagadoPor = pagadoPor;
	}

	public int getAno() {
		return getFecha().getYear();
	}

	public int getMes() {
		return getFecha().getMonthValue();
	}

	public int getSemana() {
		return getFecha().get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
	}

	@Override
	public String toString() {
		return "Gasto{" + "cantidad=" + cantidad + ", fecha=" + fecha + ", categoria=" + categoria + '}';
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Gasto other = (Gasto) obj;
		return Objects.equals(id, other.id);
	}

}