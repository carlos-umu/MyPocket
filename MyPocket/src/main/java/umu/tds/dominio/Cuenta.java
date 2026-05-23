package umu.tds.dominio;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import umu.tds.filtros.IFiltro;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "tipoImplementacion")
@JsonSubTypes({ @JsonSubTypes.Type(value = CuentaPersonal.class, name = "CuentaPersonal"),
		@JsonSubTypes.Type(value = CuentaCompartida.class, name = "CuentaCompartida") })
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public abstract class Cuenta {

	private UUID id; // Identificador único
	private String nombre;
	private List<Gasto> gastos;

	// Constructores para Jackson y para inicialización básica
	protected Cuenta() {
		this.gastos = new ArrayList<>();
		this.id = UUID.randomUUID(); // El id inicialmente siempre será NULL
	}

	protected Cuenta(String nombre) {
		this(); // <--- IMPORTANTE: Llama al constructor vacío para inicializar ID y lista
		this.nombre = nombre;
	}

	// --- MÉTODOS PRINCIPALES ---

	public Gasto agregarGasto(double cantidad, LocalDate fecha, Categoria cat, Persona pagador) {
		Gasto nuevo = new Gasto(cantidad, fecha, cat, pagador);
		this.gastos.add(nuevo);
		return nuevo;
	}

	public void borrarGasto(Gasto gasto) {
		this.gastos.remove(gasto);
	}

	public void modificarGasto(Gasto gasto, double cantidad, LocalDate fecha, Categoria categoria, Persona pagadoPor) {
		gastos.stream().filter(g -> g.equals(gasto)).findFirst().ifPresent(g -> {
			if (cantidad >= 0)
				g.setCantidad(cantidad);
			if (fecha != null)
				g.setFecha(fecha);
			if (categoria != null)
				g.setCategoria(categoria);
			if (pagadoPor != null)
				g.setPagadoPor(pagadoPor);
		});
	}

	public List<Gasto> filtrarGastos(List<IFiltro> filtros) {
		// Si no hay filtros, devolvemos todo
		if (filtros == null || filtros.isEmpty()) {
			return new ArrayList<>(this.gastos);
		}

		return this.gastos.stream().filter(gasto ->
		// El gasto debe pasar TODOS los filtros de la lista
		filtros.stream().allMatch(filtro -> filtro.esValido(gasto))).collect(Collectors.toList());
	}

	// --- GETTERS Y SETTERS ---

	// get y set para JSON
	public UUID getId() {
		return id;
	}

	@JsonProperty("id")
	private void setId(UUID id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Gasto> getGastos() {
		return Collections.unmodifiableList(gastos);
	}

	// --- EQUALS Y HASHCODE (Basados en ID) ---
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
		Cuenta other = (Cuenta) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return nombre;
	}

	@JsonIgnore
	public Map<String, Double> getEstadisticasPorCategoria() {
		return gastos.stream().collect(
				Collectors.groupingBy(g -> g.getCategoria().getNombre(), Collectors.summingDouble(Gasto::getCantidad)));
	}

}
