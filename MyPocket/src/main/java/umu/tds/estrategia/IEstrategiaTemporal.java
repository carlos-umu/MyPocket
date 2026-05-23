package umu.tds.estrategia;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import umu.tds.dominio.Alerta;
import umu.tds.dominio.Gasto;

//Necesario para Jackson porque ahora guardaremos la interfaz dentro de Alerta
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "tipo")
@JsonSubTypes({ @JsonSubTypes.Type(value = EstrategiaSemanal.class, name = "Semanal"),
		@JsonSubTypes.Type(value = EstrategiaMensual.class, name = "Mensual") })

public interface IEstrategiaTemporal {

	double verificar(Alerta alerta, List<Gasto> gastos);

	@JsonIgnore
	String getNombreEstrategia();
}
