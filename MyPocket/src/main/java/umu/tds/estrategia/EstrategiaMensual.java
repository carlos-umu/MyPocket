package umu.tds.estrategia;

import java.util.List;

import umu.tds.dominio.Alerta;
import umu.tds.dominio.Gasto;

public class EstrategiaMensual implements IEstrategiaTemporal {

	@Override
	public double verificar(Alerta alerta, List<Gasto> gastos) {
		// La alerta es válida SOLO en su mes de creación
		int mes = alerta.getMesAlerta();
		int ano = alerta.getAnoAlerta();

		return gastos.stream().filter(g -> g.getMes() == mes).filter(g -> g.getAno() == ano)
				.mapToDouble(Gasto::getCantidad).sum();
	}

	@Override
	public String getNombreEstrategia() {
		return "mensual";
	}
}
