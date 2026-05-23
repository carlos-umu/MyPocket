package umu.tds.vista;

import com.google.common.base.Preconditions;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Window;
import javafx.util.StringConverter;
import umu.tds.controlador.ControladorLogicaNegocio;
import umu.tds.dominio.Alerta;
import umu.tds.dominio.Categoria;

public class VentanaGestionAlertasController {

	// Singleton del negocio
	private final ControladorLogicaNegocio logica = ControladorLogicaNegocio.getInstancia();

	// --- Elementos FXML ---
	@FXML
	private TableView<Alerta> tablaAlertas;
	@FXML
	private TableColumn<Alerta, String> colPeriodo;
	@FXML
	private TableColumn<Alerta, Number> colLimite;
	@FXML
	private TableColumn<Alerta, String> colCategoria;

	@FXML
	private ChoiceBox<String> choicePeriodo;
	@FXML
	private TextField campoLimite;

	// Usamos Categoria (objeto), no String
	@FXML
	private ComboBox<Categoria> comboCategoria;

	@FXML
	private Button btnCrear;
	@FXML
	private Button btnEliminar;

	@FXML
	public void initialize() {
		Preconditions.checkNotNull(tablaAlertas, "No se ha podido crear la tabla de alertas");

		configurarTabla();
		cargarDatosFormulario();
		cargarAlertasEnTabla();

		// Para que no deje eliminar hasta que selecciones la alerta
		btnEliminar.disableProperty().bind(tablaAlertas.getSelectionModel().selectedItemProperty().isNull());
	}

	private void configurarTabla() {
		// 1. Columna Periodo: Como eliminamos el atributo 'periodo', lo deducimos de la
		// clase
		colPeriodo.setCellValueFactory(cellData -> {
			Alerta a = cellData.getValue();
			return new SimpleStringProperty(a.getNombrePeriodo());
		});

		// 2. Columna Límite
		colLimite.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getLimite()));

		// 3. Columna Categoría: Manejar el null (Todas)
		colCategoria.setCellValueFactory(cellData -> {
			Categoria cat = cellData.getValue().getCategoria();
			return new SimpleStringProperty(cat == null ? "Todas" : cat.getNombre());
		});
	}

	private void cargarDatosFormulario() {
		// Periodos (Strings fijos)
		choicePeriodo.getItems().addAll(logica.getNombresPeriodosDisponibles());
		choicePeriodo.getSelectionModel().selectFirst();

		// Categorías: Cargamos objetos y añadimos una opción "Todas" (null)
		comboCategoria.getItems().add(null); // null representa "Todas"
		comboCategoria.getItems().addAll(logica.getCategorias());

		// Formateador para que en el ComboBox se vea "Todas" en lugar de hueco vacío
		comboCategoria.setConverter(new StringConverter<Categoria>() {
			@Override
			public String toString(Categoria c) {
				return c == null ? "Todas las categorías" : c.getNombre();
			}

			@Override
			public Categoria fromString(String string) {
				return null; // No editable, no necesario
			}
		});
		comboCategoria.getSelectionModel().selectFirst();
	}

	private void cargarAlertasEnTabla() {
		tablaAlertas.getItems().setAll(logica.getAlertas());
		tablaAlertas.refresh();
	}

	@FXML
	private void crearAlerta() {
		try {
			// 1. Validaciones
			String periodoSel = choicePeriodo.getValue();
			Preconditions.checkNotNull(periodoSel, "Seleccione periodo.");

			String limiteStr = campoLimite.getText();
			Preconditions.checkArgument(!limiteStr.isEmpty(), "Introduzca un límite.");

			Double limite = Double.parseDouble(limiteStr);

			Categoria categoriaSel = comboCategoria.getValue(); // Puede ser null ("Todas")

			// 2. Crear el objeto Alerta adecuado (Patrón Estrategia/Factoria en Vista)
			logica.crearAlerta(limite, categoriaSel, periodoSel);

			// 3. Refrescar
			cargarAlertasEnTabla();
			campoLimite.clear();
			DialogoUtils.mostrarInfo("Info", "Alerta creada correctamente.", getStage());
		} catch (NumberFormatException e) {
			DialogoUtils.mostrarError("Error", "El límite debe ser un número.", getStage());
		} catch (Exception e) {
			DialogoUtils.mostrarError("Error", e.getMessage(), getStage());
		}
	}

	@FXML
	private void eliminarAlerta() {
		Alerta seleccionada = tablaAlertas.getSelectionModel().getSelectedItem();
		// Llamada al método correcto del controlador (borrarAlerta)
		logica.borrarAlerta(seleccionada);
		cargarAlertasEnTabla();
		DialogoUtils.mostrarInfo("Info", "Alerta eliminada.", getStage());
	}

	private Window getStage() {
		return tablaAlertas.getScene().getWindow();
	}
}
