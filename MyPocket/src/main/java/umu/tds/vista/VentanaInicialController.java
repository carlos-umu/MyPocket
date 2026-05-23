package umu.tds.vista;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class VentanaInicialController {
	@FXML
	private Button botonIniciar;

	// Para reescalar el fondo:
	@FXML
	private StackPane root;
	@FXML
	private ImageView fondo;

	@FXML
	public void initialize() {
		// Hacer que el fondo ocupe SIEMPRE todo el tamaño de la ventana
		fondo.fitWidthProperty().bind(root.widthProperty());
		fondo.fitHeightProperty().bind(root.heightProperty());
	}

	/**
	 * Este método se llama cuando se pulsa el botón "Iniciar".
	 */
	@FXML
	public void irASiguientePantalla(ActionEvent event) {

		SceneManager.getInstancia().cambiarAPantallaPrincipal();

	}
}
