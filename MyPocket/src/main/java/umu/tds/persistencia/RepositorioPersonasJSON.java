package umu.tds.persistencia;

import java.util.ArrayList;
import java.util.List;

import umu.tds.dominio.Persona;

public class RepositorioPersonasJSON implements IRepositorioPersonas {

	private static RepositorioPersonasJSON instancia;
	private ServicioPersistencia servicio = ServicioPersistencia.getInstancia();

	private RepositorioPersonasJSON() {
	}

	public static RepositorioPersonasJSON getInstancia() {
		if (instancia == null) {
			instancia = new RepositorioPersonasJSON();
		}
		return instancia;
	}

	@Override
	public void addPersona(Persona persona) {
		if (buscarPorNombre(persona.getNombre()) == null) {
			servicio.getDatos().getPersonas().add(persona);
			servicio.guardarDatos();
		}
	}

	@Override
	public void removePersona(Persona persona) {
		servicio.getDatos().getPersonas().remove(persona);
		servicio.guardarDatos();
	}

	@Override
	public List<Persona> getAllPersonas() {
		return new ArrayList<>(servicio.getDatos().getPersonas());
	}

	@Override
	public Persona buscarPorNombre(String nombre) {
		return getAllPersonas().stream().filter(p -> p.getNombre().equalsIgnoreCase(nombre)).findFirst().orElse(null);
	}

}
