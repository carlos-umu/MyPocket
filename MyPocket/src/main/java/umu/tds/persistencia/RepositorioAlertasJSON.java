package umu.tds.persistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import umu.tds.dominio.Alerta;
import umu.tds.dominio.Categoria;

public class RepositorioAlertasJSON implements IRepositorioAlertas {

	private static RepositorioAlertasJSON instancia;
	private ServicioPersistencia servicio = ServicioPersistencia.getInstancia();

	private RepositorioAlertasJSON() {
	}

	public static RepositorioAlertasJSON getInstancia() {
		if (instancia == null)
			instancia = new RepositorioAlertasJSON();
		return instancia;
	}

	@Override
	public void addAlerta(Alerta alerta) {
		servicio.getDatos().getAlertas().add(alerta);
		servicio.guardarDatos();
	}

	@Override
	public void removeAlerta(Alerta alerta) {
		servicio.getDatos().getAlertas().remove(alerta);
		servicio.guardarDatos();
	}

	@Override
	public void updateAlerta(Alerta alertaModificada) {
		List<Alerta> listaAlertas = servicio.getDatos().getAlertas();
		for (int i = 0; i < listaAlertas.size(); i++) {
			if (listaAlertas.get(i).getId().equals(alertaModificada.getId())) {
				// Sobrescribimos el objeto en esa posición
				listaAlertas.set(i, alertaModificada);
				servicio.guardarDatos();
				return;
			}
		}
	}

	@Override
	public List<Alerta> getAllAlertas() {
		return new ArrayList<>(servicio.getDatos().getAlertas());
	}

	@Override
	public Alerta buscarAlerta(double precio, Categoria categoria, String tipo) {
		return servicio.getDatos().getAlertas().stream().filter(a -> Objects.equals(a.getCategoria(), categoria))
				.filter(a -> Double.compare(precio, a.getLimite()) == 0)
				.filter(a -> a.getTipoAlerta().getClass().getSimpleName().contains(tipo)).findFirst().orElse(null);

	}

}
