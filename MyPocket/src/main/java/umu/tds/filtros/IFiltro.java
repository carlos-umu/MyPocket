package umu.tds.filtros;

import umu.tds.dominio.Gasto;

public interface IFiltro {
	boolean esValido(Gasto gasto); // Método que implementaran los filtros nuevos
}
