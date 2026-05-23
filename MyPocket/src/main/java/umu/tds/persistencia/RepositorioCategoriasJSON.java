package umu.tds.persistencia;

import java.util.List;

import umu.tds.dominio.Categoria;

import java.util.ArrayList;

public class RepositorioCategoriasJSON implements IRepositorioCategorias {

	private static RepositorioCategoriasJSON instancia;
	private ServicioPersistencia servicio = ServicioPersistencia.getInstancia();

	private RepositorioCategoriasJSON() {
	}

	public static RepositorioCategoriasJSON getInstancia() {
		if (instancia == null)
			instancia = new RepositorioCategoriasJSON();
		return instancia;
	}

	@Override
	public void addCategoria(Categoria categoria) {
		if (buscarPorNombre(categoria.getNombre()) == null) {
			servicio.getDatos().getCategorias().add(categoria);
			servicio.guardarDatos();
		}
	}

	@Override
	public void removeCategoria(Categoria categoria) {
		servicio.getDatos().getCategorias().remove(categoria);
		servicio.guardarDatos();
	}

	@Override
	public List<Categoria> getAllCategorias() {
		return new ArrayList<>(servicio.getDatos().getCategorias());
	}

	@Override
	public Categoria buscarPorNombre(String nombre) {
		return getAllCategorias().stream().filter(c -> c.getNombre().equalsIgnoreCase(nombre)).findFirst().orElse(null);
	}
}
