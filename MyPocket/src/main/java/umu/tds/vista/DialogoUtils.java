package umu.tds.vista;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Window;

public class DialogoUtils {

	public static void mostrarError(String titulo, String mensaje, Window owner) {
		crearAlerta(AlertType.ERROR, titulo, mensaje, owner);
	}

	public static void mostrarInfo(String titulo, String mensaje, Window owner) {
		crearAlerta(AlertType.INFORMATION, titulo, mensaje, owner);
	}

	private static void crearAlerta(AlertType tipo, String titulo, String mensaje, Window owner) {
		Alert alerta = new Alert(tipo);
		alerta.setTitle(titulo);
		alerta.setHeaderText(null);
		alerta.setContentText(mensaje);
		alerta.setResizable(true);

		if (owner != null) {
			alerta.initOwner(owner);
		}

		alerta.showAndWait();
	}
}