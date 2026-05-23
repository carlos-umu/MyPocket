package umu.tds.importacion;

public class FactoriaImportadores {
	private static final String PAQUETE = "umu.tds.importacion.";
	private static FactoriaImportadores instancia;

	private FactoriaImportadores() {
	}

	public static FactoriaImportadores getInstancia() {
		if (instancia == null)
			instancia = new FactoriaImportadores();
		return instancia;
	}

	public IImportadorGastos crearImportador(String tipo) {
		String claseImportador = PAQUETE + "Importador" + tipo;
		try {
			return (IImportadorGastos) Class.forName(claseImportador).getDeclaredConstructor().newInstance();

		} catch (Exception e) {
			throw new RuntimeException("No se encontro la clase " + claseImportador + " " + e.getMessage());
		}
	}
}
