package umu.tds.estrategia;

import java.util.List;

import umu.tds.dominio.Alerta;
import umu.tds.dominio.Gasto;

public class EstrategiaSemanal implements IEstrategiaTemporal {

	@Override
	public double verificar(Alerta alerta, List<Gasto> gastos) {
		// 2. La alerta es válida SOLO en su semana de creación
		int semana = alerta.getSemanaAlerta();
		int ano = alerta.getAnoAlerta();

		return gastos.stream().filter(g -> g.getSemana() == semana).filter(g -> g.getAno() == ano)
				.mapToDouble(Gasto::getCantidad).sum();
	}

	@Override
	public String getNombreEstrategia() {
		return "semanal";
	}
}
