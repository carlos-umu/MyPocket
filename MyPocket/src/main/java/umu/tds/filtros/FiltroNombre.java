package umu.tds.filtros;

import umu.tds.dominio.Gasto;

public class FiltroNombre implements IFiltro {
	private final String nombreBuscado;

	public FiltroNombre(String nombre) {
		this.nombreBuscado = nombre;
	}

	@Override
	public boolean esValido(Gasto g) {
		if (this.nombreBuscado == null) {
			return true;
		}
		return g.getCategoria().getNombre().toLowerCase().contains(nombreBuscado.toLowerCase());

	}
}
