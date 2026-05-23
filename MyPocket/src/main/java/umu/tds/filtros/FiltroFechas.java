package umu.tds.filtros;

import java.time.LocalDate;

import umu.tds.dominio.Gasto;

public class FiltroFechas implements IFiltro {

	private final LocalDate fechaInicio;
	private final LocalDate fechaFin;

	public FiltroFechas(LocalDate inicio, LocalDate fin) {
		this.fechaInicio = inicio;
		this.fechaFin = fin;
	}

	@Override
	public boolean esValido(Gasto g) {
		LocalDate fechaDelGasto = g.getFecha();
		return (fechaInicio == null || !fechaDelGasto.isBefore(fechaInicio))
				&& (fechaFin == null || !fechaDelGasto.isAfter(fechaFin));
	}
	// Cogemos la fecha del gasto
	// Comprobaciones son dos
	// 1)Si es null dejamos pasar
	// 2)Si fecha del gasto es igual o posterior a la de incio pasa
	// 2.1)Si fecha del gasto es igual o anterior a la de fin pasa
}
