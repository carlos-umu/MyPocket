package umu.tds.persistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import umu.tds.dominio.Categoria;
import umu.tds.dominio.Cuenta;
import umu.tds.dominio.CuentaCompartida;
import umu.tds.dominio.CuentaPersonal;
import umu.tds.dominio.Gasto;

public class RepositorioCuentasJSON implements IRepositorioCuentas {

    private static RepositorioCuentasJSON instancia;
    private ServicioPersistencia servicio = ServicioPersistencia.getInstancia();

    private RepositorioCuentasJSON() {}

	public static RepositorioCuentasJSON getInstancia() {
        if (instancia == null) instancia = new RepositorioCuentasJSON();
        return instancia;
    }

    @Override
    public void addCuenta(Cuenta cuenta) {
        // Añadimos a la lista global
        servicio.getDatos().getCuentas().add(cuenta);
        // Guardamos
        servicio.guardarDatos();
    }

    @Override
    public void removeCuenta(Cuenta cuenta) {
        servicio.getDatos().getCuentas().remove(cuenta);
        servicio.guardarDatos();
    }

    @Override
    public void updateCuenta(Cuenta cuenta) {
        // Como es referencia en memoria, ya está actualizado. Solo forzamos guardar.
        servicio.guardarDatos();
    }

    @Override
    public List<Cuenta> getAllCuentas() {
        return new ArrayList<>(servicio.getDatos().getCuentas());
    }

	@Override
	public Cuenta buscarPorNombre(String nombreCuenta) {
		return getAllCuentas().stream()
				.filter(c -> c.getNombre().equalsIgnoreCase(nombreCuenta))
				.findFirst()
				.orElse(null);
	}

	@Override
	public CuentaPersonal getCuentaPersonal() {
		return (CuentaPersonal) getAllCuentas().stream()
                .filter(c -> c instanceof CuentaPersonal)
                .findFirst()
                .orElse(null);
	}

	@Override
	public List<CuentaCompartida> getCuentasCompartidas() {
		return getAllCuentas().stream()
        .filter(c -> c instanceof CuentaCompartida)
        .map(c -> (CuentaCompartida) c)
        .collect(Collectors.toList());
	}

	@Override
	public boolean existeCuenta(String nombre) {
		return getAllCuentas().stream().
		anyMatch(c -> c.getNombre().equalsIgnoreCase(nombre));
	}

	@Override
	public Cuenta getCuentaDelGasto(Gasto gasto) {
		return getAllCuentas().stream()
        .filter(c -> c.getGastos().contains(gasto)) 
        .findFirst()
        .orElse(null);
	}

	@Override
	public boolean existeGastoConCategoria(Categoria categoria) {
		return getAllCuentas().stream()
		.flatMap(cu -> cu.getGastos().stream())
				.anyMatch(g -> g.getCategoria().equals(categoria));
	}
}

