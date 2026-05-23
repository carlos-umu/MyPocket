package umu.tds.dominio;

import java.time.LocalDate;
import java.util.Objects;
import com.google.common.base.Preconditions;

public final class Notificacion {

	private String mensaje;
	private LocalDate fecha;
	private Alerta alerta;
	private String nombreCuenta;

	// Constructor vacío necesario para Jackson
	public Notificacion() {
	}

	// Constructor principal
	public Notificacion(Alerta alerta, String nombreCuenta) {
		this.alerta = Preconditions.checkNotNull(alerta);
		this.nombreCuenta = Preconditions.checkNotNull(nombreCuenta);

		this.mensaje = alerta.getMensaje();
		this.fecha = LocalDate.now();
		this.alerta = alerta;
		this.nombreCuenta = nombreCuenta;
	}

	// --- Getters y Setters ---

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Alerta getAlerta() {
		return alerta;
	}

	public void setAlerta(Alerta alerta) {
		this.alerta = alerta;
	}

	public String getNombreCuenta() {
		return nombreCuenta;
	}

	public void setNombreCuenta(String nombreCuenta) {
		this.nombreCuenta = nombreCuenta;
	}

	// --- Métodos de Utilidad ---

	@Override
	public String toString() {
		return fecha + " [" + nombreCuenta + "]: " + mensaje;
	}

	@Override
	public int hashCode() {
		return Objects.hash(alerta, fecha, mensaje, nombreCuenta);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Notificacion other = (Notificacion) obj;
		return Objects.equals(alerta, other.alerta) && Objects.equals(fecha, other.fecha)
				&& Objects.equals(mensaje, other.mensaje) && Objects.equals(nombreCuenta, other.nombreCuenta);
	}
}
