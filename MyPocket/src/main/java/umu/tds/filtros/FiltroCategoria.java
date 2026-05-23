package umu.tds.filtros;

import umu.tds.dominio.Categoria;
import umu.tds.dominio.Gasto;

public class FiltroCategoria implements IFiltro {
	private final Categoria categoriaBuscada;

	public FiltroCategoria(Categoria c) {
		this.categoriaBuscada = c;
	}

	@Override
	public boolean esValido(Gasto g) {
		if (this.categoriaBuscada == null) {
			return true;
		} // sino hay categoria permitir todos los gastos
		return g.getCategoria().equals(categoriaBuscada); // si hay categoria permitir unicamente los de esa categoria

	}

}
