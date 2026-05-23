package umu.tds.vista;

import com.google.common.base.Preconditions;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Window;
import umu.tds.controlador.ControladorLogicaNegocio;
import umu.tds.dominio.Categoria;

public class VentanaGestionCategoriasController {

	private final ControladorLogicaNegocio controladorApp = ControladorLogicaNegocio.getInstancia();

	@FXML
	private ListView<Categoria> listaCategorias;
	@FXML
	private TextField txtNuevaCategoria;
	@FXML
	private Button btnEliminar;

	@FXML
	public void initialize() {
		cargarLista();
		// El botón eliminar estará deshabilitado mientras la selección sea nula
		btnEliminar.disableProperty().bind(listaCategorias.getSelectionModel().selectedItemProperty().isNull());
	}

	private void cargarLista() {
		listaCategorias.setItems(FXCollections.observableArrayList(controladorApp.getCategorias()));
	}

	@FXML
	public void handleAnadir() {
		try {
			String nombre = txtNuevaCategoria.getText().trim();
			Preconditions.checkArgument(nombre != null && !nombre.isEmpty(), "Añade un nombre");
			controladorApp.crearCategoria(nombre);
			txtNuevaCategoria.clear();
			cargarLista();
			DialogoUtils.mostrarInfo("Info", "Categoría añadida.", getWindow());

		} catch (NullPointerException | IllegalArgumentException e) {
			DialogoUtils.mostrarError("Error", e.getMessage(), getWindow());
		}
	}

	@FXML
	public void handleEliminar() {
		Categoria seleccionada = listaCategorias.getSelectionModel().getSelectedItem();

		try {
			controladorApp.borrarCategoria(seleccionada);
			cargarLista();
			DialogoUtils.mostrarInfo("Info", "Categoría eliminada.", getWindow());

		} catch (IllegalArgumentException e) {
			DialogoUtils.mostrarError("Error", e.getMessage(), getWindow());
		}
	}

	private Window getWindow() {
		return listaCategorias.getScene().getWindow();
	}
}
