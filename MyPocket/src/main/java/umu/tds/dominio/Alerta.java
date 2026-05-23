package umu.tds.dominio;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import umu.tds.estrategia.IEstrategiaTemporal;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id", scope = Alerta.class)
public class Alerta {

	private double limite;
	private Categoria categoria;
	private UUID id;

	// Evita notificar más de una vez por periodo
	private boolean mostrada = false;

	// Mes y año al que pertenece esta alerta actualmente
	LocalDate fechaCreacion;

	// Patrón estrategia para cada tipo de alerta (mensual/semanal)
	private IEstrategiaTemporal tipoAlerta;

	// Constructor vacío para Jackson
	public Alerta() {
	}

	// Constructor
	public Alerta(double limite, Categoria categoria, IEstrategiaTemporal tipo) {
		this.limite = limite;
		this.categoria = categoria;
		this.mostrada = false;
		fechaCreacion = LocalDate.now();
		this.tipoAlerta = tipo;
		this.id = UUID.randomUUID();
	}

	public boolean superaLimite(List<Gasto> gastos) {
		// Seleccionamos solo los gastos de la categoría de la alerta
		List<Gasto> gastosCategoria = filtrarPorCategoria(gastos);
		// Calculamos el total usando la estrategia
		double total = tipoAlerta.verificar(this, gastosCategoria);
		return total > limite;
	}

	/**
	 * Método de utilidad para filtrar por categoría. Si categoria es null,
	 * significa "Todas las categorías" (Alerta General).
	 */
	public List<Gasto> filtrarPorCategoria(List<Gasto> gastos) {
		if (this.categoria == null)
			return gastos;

		return gastos.stream().filter(g -> g.getCategoria() != null && g.esDeCategoria(this.categoria))
				.collect(Collectors.toList());
	}

	@JsonIgnore
	public String getMensaje() {
		String cat = (getCategoria() == null) ? "General" : getCategoria().getNombre();
		return "Has superado tu límite " + tipoAlerta.getNombreEstrategia() + " de " + getLimite()
				+ "€ en la categoría '" + cat + "'.";
	}

	public String getNombrePeriodo() {
		return getTipoAlerta().getNombreEstrategia();
	}

	// --- Getters y Setters ---

	public double getLimite() {
		return limite;
	}

	public void setLimite(double limite) {
		this.limite = limite;
	}

	public IEstrategiaTemporal getTipoAlerta() {
		return tipoAlerta;
	}

	public void setTipoAlerta(IEstrategiaTemporal tipo) {
		tipoAlerta = tipo;
	}

	public boolean isMostrada() {
		return mostrada;
	}

	public void setMostrada(boolean m) {
		mostrada = m;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public LocalDate getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(LocalDate fecha) {
		this.fechaCreacion = fecha;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	@JsonIgnore
	public int getAnoAlerta() {
		return fechaCreacion.getYear();
	}

	@JsonIgnore
	public int getMesAlerta() {
		return fechaCreacion.getMonthValue();
	}

	@JsonIgnore
	public int getSemanaAlerta() {
		return fechaCreacion.get(java.time.temporal.IsoFields.WEEK_OF_WEEK_BASED_YEAR);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	// Para borrar todas las notificaciones de una alerta
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Alerta other = (Alerta) obj;
		return Objects.equals(id, other.id);
	}

}
