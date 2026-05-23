package umu.tds.vista;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import umu.tds.controlador.ControladorLogicaNegocio;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.Window;

public class VentanaCrearCuentaCompController {

	private final ControladorLogicaNegocio controladorApp = ControladorLogicaNegocio.getInstancia();

	// Lista observable para que la ListView se actualice automáticamente cuando
	// añadimos personas
	private ObservableList<String> miembros = FXCollections.observableArrayList();

	// Guardamos referencias a los campos de texto de porcentajes para leerlos luego
	private List<TextField> camposPorcentaje = new ArrayList<>();

	// --- Elementos de la interfaz (FXML) ---
	@FXML
	private TextField txtNombreCuenta;
	@FXML
	private TextField txtNombrePersona;
	@FXML
	private ListView<String> listaMiembros;
	@FXML
	private RadioButton radioEquitativo;
	@FXML
	private RadioButton radioPorcentaje;
	@FXML
	private ToggleGroup tipoRepartoToggleGroup; // Agrupa los radios para que solo se seleccione uno
	@FXML
	private VBox panelPorcentajes; // Panel que ocultamos/mostramos
	@FXML
	private Button btnCrearCuenta;

	@FXML
	private void initialize() {
		// Vinculamos la lista visual con nuestros datos
		listaMiembros.setItems(miembros);

		// Configuración para que la lista muestre solo el nombre de la persona
		// (si no, mostraría umu.tds.entidades.Persona@a3f2...)
		listaMiembros.setCellFactory(lv -> new ListCell<String>() {
			@Override
			protected void updateItem(String item, boolean empty) {
				super.updateItem(item, empty);
				setText(empty || item == null ? null : item);
			}
		});

		// Listener ("Escuchador"): Detecta cuando el usuario cambia entre "Equitativo"
		// y "Porcentaje"
		tipoRepartoToggleGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
			if (newToggle == radioPorcentaje) {
				// Si elige porcentaje, mostramos el panel y generamos los campos
				actualizarPanelPorcentajes();
				panelPorcentajes.setVisible(true);
				panelPorcentajes.setManaged(true); // Hace que ocupe espacio en la ventana
			} else {
				// Si elige equitativo, ocultamos el panel
				panelPorcentajes.setVisible(false);
				panelPorcentajes.setManaged(false);
			}
		});
	}

	@FXML
	void handleAnadirPersona(ActionEvent event) {
		String nombrePersona = txtNombrePersona.getText().trim();
		if (nombrePersona.isEmpty())
			return; // No hacemos nada si está vacío

		if (!miembros.stream().anyMatch(m -> m.equalsIgnoreCase(nombrePersona))) // NO SE PERMITE AÑADIR 2 PERSONAS
																					// IGUALES
			miembros.add(nombrePersona);
		else
			DialogoUtils.mostrarInfo("Info", "Esa persona ya está en la cuenta.", getStage());

		txtNombrePersona.clear(); // Limpiamos el campo para el siguiente

		// Si estamos en modo porcentaje, hay que regenerar los campos de input
		if (radioPorcentaje.isSelected()) {
			actualizarPanelPorcentajes();
		}
	}

	/**
	 * Este método crea dinámicamente una fila (HBox) con un TextField para cada
	 * persona en la lista, permitiendo escribir su %.
	 */
	private void actualizarPanelPorcentajes() {
		panelPorcentajes.getChildren().clear(); // Borramos lo anterior
		camposPorcentaje.clear();

		// Por cada miembro, creamos una cajita para poner su %
		for (String nombreMiembro : miembros) {
			HBox fila = new HBox(10);
			Label labelNombre = new Label(nombreMiembro + ":");
			labelNombre.setPrefWidth(100);

			TextField txtPorcentaje = new TextField("0.0");
			txtPorcentaje.setUserData(nombreMiembro); // Guardamos el objeto Persona DENTRO del campo de texto

			camposPorcentaje.add(txtPorcentaje); // Lo guardamos en nuestra lista para leerlo luego

			fila.getChildren().addAll(labelNombre, txtPorcentaje, new Label("%"));
			panelPorcentajes.getChildren().add(fila); // Lo añadimos a la pantalla
		}
	}

	@FXML
	void handleCrearCuenta(ActionEvent event) {
		try {
			String nombreCuenta = txtNombreCuenta.getText().trim();

			if (nombreCuenta == null || nombreCuenta.isEmpty()) {
				DialogoUtils.mostrarError("Error", "Falta el nombre de la cuenta.", getStage());
				return;
			}
			if (miembros.isEmpty()) {
				DialogoUtils.mostrarError("Error", "Añade al menos una persona.", getStage());
				return;
			}

			Map<String, Double> porcentajes = null;
			if (radioPorcentaje.isSelected()) {
				porcentajes = leerMapaPorcentajes();
			}

			List<String> listaNombres = new ArrayList<>(miembros);

			// Llamamos al controlador
			controladorApp.crearCuenta(nombreCuenta, listaNombres, porcentajes);

			// Si todo va bien, cerramos la ventana
			cerrarVentana();

		} catch (NumberFormatException e) {
			DialogoUtils.mostrarError("Error", "Los porcentajes deben ser números.", getStage());
		} catch (IllegalArgumentException | NullPointerException e) {
			DialogoUtils.mostrarError("Error", e.getMessage(), getStage());
		}
	}

	@FXML
	void handleCancelar(ActionEvent event) {
		cerrarVentana();
	}

	private Map<String, Double> leerMapaPorcentajes() {
		Map<String, Double> porcentajes = new HashMap<>();
		for (TextField campo : camposPorcentaje) {
			String nombre = (String) campo.getUserData();
			String texto = campo.getText().trim().replace(",", ".");
			try {
				double valor = Double.parseDouble(texto);
				porcentajes.put(nombre, valor);
			} catch (NumberFormatException e) {
				throw new IllegalArgumentException("El porcentaje de '" + nombre + "' no es un número válido.");
			}
		}
		return porcentajes;
	}

	private Window getStage() {
		return btnCrearCuenta.getScene().getWindow();
	}

	private void cerrarVentana() {
		((Stage) getStage()).close();
	}
}
