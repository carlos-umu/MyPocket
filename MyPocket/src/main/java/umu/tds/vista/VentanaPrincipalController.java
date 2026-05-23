package umu.tds.vista;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import com.google.common.base.Preconditions;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Callback;
import umu.tds.controlador.ControladorLogicaNegocio;
import umu.tds.dominio.Categoria;
import umu.tds.dominio.CuentaCompartida;
import umu.tds.dominio.CuentaPersonal;
import umu.tds.dominio.Gasto;
import umu.tds.dominio.Notificacion;
import umu.tds.dominio.Persona;

public class VentanaPrincipalController {

	// Referencia al Singleton del Negocio
	private final ControladorLogicaNegocio controladorApp = ControladorLogicaNegocio.getInstancia();
	private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	// ==========================================
	// PESTAÑA 1: GASTOS PERSONALES
	// ==========================================
	@FXML
	private TextField txtCantidadPersonal;
	@FXML
	private DatePicker dateFechaPersonal;
	@FXML
	private ComboBox<Categoria> comboCategoriaPersonal;
	@FXML
	private Label lblStatusPersonal;
	@FXML
	private TableView<Gasto> tablaGastosPersonal;

	// Columnas Tabla Personal
	@FXML
	private TableColumn<Gasto, LocalDate> colFechaPersonal;
	@FXML
	private TableColumn<Gasto, Categoria> colCategoriaPersonal;
	@FXML
	private TableColumn<Gasto, Double> colCantidadPersonal;

	// Campos para Editar
	@FXML
	private TextField cantidadEditGastoP;
	@FXML
	private DatePicker fechaEditGastoP;
	@FXML
	private ComboBox<Categoria> categoriasEditGastoP;

	// Campos para los filtros
	@FXML
	private ComboBox<Categoria> filtroCategoriaPersonal;
	@FXML
	private DatePicker filtroFechaInicioPersonal;
	@FXML
	private DatePicker filtroFechaFinPersonal;

	// ==========================================
	// PESTAÑA 2: CUENTAS COMPARTIDAS
	// ==========================================
	@FXML
	private ListView<CuentaCompartida> listaCuentasCompartidas;
	@FXML
	private Label lblNombreCuenta;

	@FXML
	private TableView<Persona> tablaSaldos;
	@FXML
	private TableColumn<Persona, String> colMiembro;
	@FXML
	private TableColumn<Persona, Double> colSaldo;

	@FXML
	private TableView<Gasto> tablaGastosCuenta;
	@FXML
	private TableColumn<Gasto, LocalDate> colFechaCuenta;
	@FXML
	private TableColumn<Gasto, Categoria> colCategoriaCuenta;
	@FXML
	private TableColumn<Gasto, Persona> colPagadorCuenta;
	@FXML
	private TableColumn<Gasto, Double> colCantidadCuenta;

	@FXML
	private TextField txtCantidadCuenta;
	@FXML
	private DatePicker dateFechaCuenta;
	@FXML
	private ComboBox<Categoria> comboCategoriaCuenta;
	@FXML
	private ComboBox<Persona> comboPagador;
	@FXML
	private Label lblStatusCuenta;

	// Campos para los filtros
	@FXML
	private ComboBox<Categoria> filtroCategoriaCompartida;
	@FXML
	private DatePicker filtroFechaInicioCompartida;
	@FXML
	private DatePicker filtroFechaFinCompartida;
	@FXML
	private TextField txtFiltroNombre;

	// ==========================================
	// PESTAÑA 3: INFORMES
	// ==========================================
	@FXML
	private BarChart<String, Number> barChartPersonal;
	@FXML
	private PieChart pieChartPersonal;
	@FXML
	private VBox contenedorGraficos; // <- actualizacion dinamica para las cuentas compartidas

	// ==========================================
	// PESTAÑA 4: NOTIFICACIONES
	// ==========================================
	@FXML
	private TableView<Notificacion> tablaNotificaciones;
	@FXML
	private TableColumn<Notificacion, LocalDate> colFechaNotif;
	@FXML
	private TableColumn<Notificacion, String> colCuentaNotif; // (Opcional si lo añadiste)
	@FXML
	private TableColumn<Notificacion, String> colMensajeNotif;

	/**
	 * Método de inicialización. JavaFX lo llama automáticamente.
	 */
	@FXML
	public void initialize() {
		inicializarPestanaPersonal();
		inicializarPestanaCompartida();
		inicializarPestanaNotificaciones();
		refrescarTodo();
	}

	private void inicializarPestanaPersonal() {
		dateFechaPersonal.setValue(LocalDate.now());
		configurarTablaPersonal();
		cargarCategorias(comboCategoriaPersonal);
		cargarCategorias(categoriasEditGastoP);
		cargarCategoriasFiltro();

		// Listener tabla personal
		tablaGastosPersonal.getSelectionModel().selectedItemProperty().addListener((obs, old, val) -> {
			if (val != null) {
				cantidadEditGastoP.setText(String.valueOf(val.getCantidad()));
				fechaEditGastoP.setValue(val.getFecha());
				categoriasEditGastoP.setValue(val.getCategoria());
			}
		});
	}

	private void inicializarPestanaCompartida() {
		dateFechaCuenta.setValue(LocalDate.now());
		cargarCategorias(comboCategoriaCuenta);
		configurarTablasCompartidas();

		// Listener lista cuentas
		listaCuentasCompartidas.getSelectionModel().selectedItemProperty().addListener((obs, old, val) -> {
			if (val != null)
				cargarDetallesCuentaSeleccionada(val);
		});
	}

	private void inicializarPestanaNotificaciones() {
		configurarColumnaFecha(colFechaNotif);
		colMensajeNotif.setCellValueFactory(new PropertyValueFactory<>("mensaje"));
		colCuentaNotif.setCellValueFactory(new PropertyValueFactory<>("nombreCuenta"));
	}

	private void refrescarTodo() {
		refrescarTablaGastosPersonal();
		refrescarListaCuentasCompartidas();
		actualizarGraficos();
		refrescarNotificaciones();
		cargarCategorias();
	}

	private void refrescarCuentaCompartida(CuentaCompartida c) {
		txtCantidadCuenta.clear();
		cargarDetallesCuentaSeleccionada(c); // Refrescar saldos y tabla
		refrescarNotificaciones();
		actualizarGraficos();
	}

	// ==========================================
	// LÓGICA GASTOS PERSONALES
	// ==========================================

	@FXML // Botón "Guardar Gasto"
	public void handleGuardarGastoPersonal(ActionEvent event) {
		try {
			double cant = leerCantidad(txtCantidadPersonal);

			LocalDate fecha = leerFecha(dateFechaPersonal);
			Categoria cat = leerCombo(comboCategoriaPersonal, "Categoría");

			// Llamada al Negocio
			controladorApp.registrarGastoPersonal(cant, fecha, cat);

			// Limpieza y Refresco
			txtCantidadPersonal.clear();
			lblStatusPersonal.setText("Gasto guardado correctamente.");
			refrescarTodo();

		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}

	@FXML
	public void handleEditarGastoPersonal(ActionEvent event) {
		try {
			Gasto g = obtenerGastoSeleccionado(tablaGastosPersonal);

			double cant = leerCantidad(cantidadEditGastoP);
			LocalDate fecha = leerFecha(fechaEditGastoP);
			Categoria cat = leerCombo(categoriasEditGastoP, "Categoría");

			controladorApp.modificarGasto(g, cant, fecha, cat, null);

			cantidadEditGastoP.clear();
			lblStatusPersonal.setText("Gasto editado Correctamente.");
			refrescarTodo();

		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}

	@FXML
	public void handleEliminarGastoPersonal(ActionEvent event) {
		try {
			Gasto g = obtenerGastoSeleccionado(tablaGastosPersonal);

			controladorApp.borrarGasto(g);
			lblStatusPersonal.setText("Gasto eliminado.");
			refrescarTodo();
		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}

	// ==========================================
	// LÓGICA CUENTAS COMPARTIDAS
	// ==========================================

	@FXML // Menú "Crear Cuenta Compartida"
	public void handleCrearCuentaCompartida(ActionEvent event) {
		// 1. Obtener la ventana actual para bloquearla
		Window owner = lblStatusPersonal.getScene().getWindow();

		// 2. Delegar la apertura al SceneManager
		boolean exito = SceneManager.getInstancia().abrirVentanaCuentas("Crear Nueva Cuenta", owner);

		if (exito) {
			refrescarListaCuentasCompartidas(); // Actualizar lista al volver
			actualizarGraficos();
		}
	}

	@FXML // Botón "Guardar Gasto" en cuenta compartida
	public void handleGuardarGastoCompartido(ActionEvent event) {

		try {
			CuentaCompartida cuenta = obtenerCuentaSeleccionada();

			double cant = leerCantidad(txtCantidadCuenta);
			LocalDate fecha = leerFecha(dateFechaCuenta);
			Categoria cat = leerCombo(comboCategoriaCuenta, "categoría");
			Persona pagador = leerCombo(comboPagador, "quién paga");

			controladorApp.registrarGasto(cuenta, cant, fecha, cat, pagador);

			refrescarCuentaCompartida(cuenta); // Actualizar gráficos, tabla, etc
			lblStatusCuenta.setText("Gasto creado correctamente.");
			txtCantidadCuenta.clear();

		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}

	@FXML // Botón "Editar Gasto" en cuenta compartida
	public void handleEditarGastoCompartido(ActionEvent event) {
		try {
			CuentaCompartida cuenta = obtenerCuentaSeleccionada();
			Gasto g = obtenerGastoSeleccionado(tablaGastosCuenta);

			// 2. Recoger datos de la ventana
			double cant = leerCantidad(txtCantidadCuenta);
			LocalDate fecha = leerFecha(dateFechaCuenta);
			Categoria cat = leerCombo(comboCategoriaCuenta, "categoría");
			Persona pagador = leerCombo(comboPagador, "quién paga");

			controladorApp.modificarGasto(g, cant, fecha, cat, pagador);

			// 3. Refrescar la vista
			refrescarCuentaCompartida(cuenta);
			lblStatusCuenta.setText("Gasto editado correctamente.");
			txtCantidadCuenta.clear();

		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}

	@FXML // Botón "Eliminar Gasto" en cuenta compartida
	public void handleEliminarGastoCompartido(ActionEvent event) {
		try {
			CuentaCompartida cuenta = obtenerCuentaSeleccionada();
			Gasto g = obtenerGastoSeleccionado(tablaGastosCuenta);

			controladorApp.borrarGasto(g);

			refrescarCuentaCompartida(cuenta);
			lblStatusCuenta.setText("Gasto eliminado correctamente.");
			txtCantidadCuenta.clear();
		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}

	private void cargarDetallesCuentaSeleccionada(CuentaCompartida cuenta) {
		lblNombreCuenta.setText(cuenta.getNombre());
		tablaSaldos.setItems(FXCollections.observableArrayList(cuenta.getPersonas()));
		tablaGastosCuenta.setItems(FXCollections.observableArrayList(cuenta.getGastos()));
		comboPagador.setItems(FXCollections.observableArrayList(cuenta.getPersonas()));
		tablaSaldos.refresh(); // Forzar repintado de saldos
		tablaGastosCuenta.refresh(); // Forzar actualizacion cuentas compartidas
	}

	// Botones/handlers de los filtros
	@FXML
	private void handleFiltrarGastosPersonales(ActionEvent event) {
		List<Gasto> filtrados = controladorApp.filtrarGastosPersonales(filtroCategoriaPersonal.getValue(),
				filtroFechaInicioPersonal.getValue(), filtroFechaFinPersonal.getValue(), txtFiltroNombre.getText());
		ejecutarFiltrado(filtroCategoriaPersonal, filtroFechaInicioPersonal, filtroFechaFinPersonal,
				tablaGastosPersonal, filtrados);
	}

	@FXML
	private void handleLimpiarFiltrosPersonales(ActionEvent event) {
		limpiarCamposFiltro(filtroCategoriaPersonal, filtroFechaInicioPersonal, filtroFechaFinPersonal);
		refrescarTablaGastosPersonal();
	}

	@FXML
	private void handleFiltrarGastosCompartidos(ActionEvent event) {
//        CuentaCompartida cuenta = obtenerCuentaSeleccionada(); // Usamos tu helper
//        
//        List<Gasto> filtrados = controladorApp.filtrarGastos(
//            cuenta,
//            filtroCategoriaCompartida.getValue(), 
//            filtroFechaInicioCompartida.getValue(), 
//            filtroFechaFinCompartida.getValue()
//        );
//        ejecutarFiltrado(filtroCategoriaCompartida, filtroFechaInicioCompartida, filtroFechaFinCompartida, 
//                         tablaGastosCuenta, filtrados);
	}

	@FXML
	private void handleLimpiarFiltrosCompartidos(ActionEvent event) {
		limpiarCamposFiltro(filtroCategoriaCompartida, filtroFechaInicioCompartida, filtroFechaFinCompartida);
		refrescarListaCuentasCompartidas();
	}

	private void ejecutarFiltrado(ComboBox<Categoria> combo, DatePicker dpInicio, DatePicker dpFin,
			TableView<Gasto> tabla, List<Gasto> listaFiltrada) {

		tabla.setItems(FXCollections.observableArrayList(listaFiltrada));
	}

	private void limpiarCamposFiltro(ComboBox<Categoria> combo, DatePicker dpInicio, DatePicker dpFin) {
		combo.setValue(null);
		dpInicio.setValue(null);
		dpFin.setValue(null);
	}

	// ==========================================
	// LÓGICA CATEGORÍAS Y ALERTAS
	// ==========================================

	private void cargarCategorias() {
		cargarCategorias(comboCategoriaPersonal);
		cargarCategorias(categoriasEditGastoP);
		cargarCategorias(comboCategoriaCuenta);
		cargarCategoriasFiltro();
	}

	@FXML
	public void handleGestionCategorias(ActionEvent event) {

		Window owner = lblStatusPersonal.getScene().getWindow();

		boolean exito = SceneManager.getInstancia().abrirVentanaCategorias("Gestionar Categorías", owner);

		if (exito) {
			// AL VOLVER: Refrescar todos los ComboBox de Categorias
			cargarCategorias();
			return;
		}

	}

	@FXML
	public void handleGestionAlertas() {

		Window owner = lblStatusPersonal.getScene().getWindow();

		boolean exito = SceneManager.getInstancia().abrirVentanaAlertas("Gestionar Alertas", owner);

		if (exito) {
			// AL VOLVER: Refrescar todas las notificaciones
			refrescarNotificaciones();
			return;
		}
		DialogoUtils.mostrarError("Error", "No se pudo abrir la ventana de alertas.", owner);
	}

	// ==========================================
	// LÓGICA IMPORTACIÓN
	// ==========================================

	@FXML
	public void handleImportarGastos() {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Importar Gastos");

		// Establecer directorio inicial
		fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));

		// Filtro para mostrar solo CSV
		fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Archivos CSV", "*.csv"),
				new FileChooser.ExtensionFilter("Todos los archivos", "*.*"));

		Stage stage = SceneManager.getInstancia().getStage();

		File ficheroSeleccionado = fileChooser.showOpenDialog(stage);

		// 4. Procesar si el usuario eligió algo (si da a Cancelar es null)
		if (ficheroSeleccionado != null) {

			try {
				// Llamamos al controlador y recogemos la lista de errores/warnings
				List<String> errores = controladorApp.procesarImportacion(ficheroSeleccionado);

				// 5. Mostrar resultado al usuario
				if (errores.isEmpty()) {
					DialogoUtils.mostrarInfo("Importación Exitosa", "Se han importado todos los gastos correctamente.",
							stage);

				} else {
					mostrarAlertaErrores(errores);
				}

			} catch (Exception e) {
				DialogoUtils.mostrarError("Error Crítico", "No se pudo importar el archivo:\n" + e.getMessage(), stage);

				e.printStackTrace();
			}
			refrescarTodo();
		}
	}

	// ==========================================
	// ACTUALIZACIÓN Y GRÁFICOS
	// ==========================================

	/**
	 * Este método coordina la actualización de todos los gráficos (Personales y
	 * Compartidos). Pide los datos al Controlador (MVC) y delega el pintado a otros
	 * métodos.
	 */
	private void actualizarGraficos() {
		// --- A. Gráficos de la Cuenta Personal ---
		CuentaPersonal personal = controladorApp.getCuentaPersonal();

		Map<String, Double> statsPersonal = controladorApp.getEstadisticasPorCategoria(personal);

		pintarGraficos(barChartPersonal, pieChartPersonal, statsPersonal);

		// --- B. Gráficos de la Cuentas Compartidas ---
		actualizarGraficosCuentasCompartidas();
	}

	private void actualizarGraficosCuentasCompartidas() {
		// Borramos gráficos de cuentas compartidas para no duplicarlos
		contenedorGraficos.getChildren()
				.removeIf(n -> n != barChartPersonal.getParent().getParent() && n != barChartPersonal.getParent()
						&& !(n instanceof Label && ((Label) n).getText().equals("Tu Cuenta Personal")));

		// Recorremos las cuentas y creamos sus gráficos
		for (CuentaCompartida c : controladorApp.getCuentasCompartidas()) {
			Map<String, Double> statsCompartida = controladorApp.getEstadisticasPorCategoria(c);
			agregarGraficosCuentaCompartida(c, statsCompartida);
		}
	}

	private void agregarGraficosCuentaCompartida(CuentaCompartida cuenta, Map<String, Double> totales) {

		Label titulo = new Label("Cuenta Compartida: " + cuenta.getNombre());
		titulo.setStyle("-fx-font-weight: bold; -fx-font-size: 16;");

		// Crear gráficos
		BarChart<String, Number> bar = new BarChart<>(new CategoryAxis(), new NumberAxis());
		bar.setPrefSize(450, 300);

		PieChart pie = new PieChart();
		pie.setPrefSize(400, 300);

		pintarGraficos(bar, pie, totales);

		HBox hbox = new HBox(20, bar, pie);
		hbox.setAlignment(Pos.CENTER);

		VBox bloque = new VBox(10, titulo, hbox);
		bloque.setStyle("-fx-padding: 10; -fx-border-color: lightgray; -fx-border-width: 0 0 1 0;");

		// Añadir a la ventana
		contenedorGraficos.getChildren().add(bloque);
	}

	private void pintarGraficos(BarChart<String, Number> barras, PieChart pastel,
			Map<String, Double> totalPorCategoria) {
		barras.getData().clear();
		pastel.getData().clear();

		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Gastos");

		for (Map.Entry<String, Double> entry : totalPorCategoria.entrySet()) {
			series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
			pastel.getData().add(new PieChart.Data(entry.getKey(), entry.getValue()));
		}

		barras.getData().add(series);
	}

	private void refrescarNotificaciones() {
		tablaNotificaciones.setItems(FXCollections.observableArrayList(controladorApp.getNotificaciones()));
		tablaNotificaciones.refresh();
	}

	// ==========================================
	// MÉTODOS AUXILIARES
	// ==========================================

	private void refrescarTablaGastosPersonal() {

		tablaGastosPersonal.setItems(FXCollections.observableArrayList(controladorApp.getGastosPersonales()));
		tablaGastosPersonal.refresh();
	}

	private void refrescarListaCuentasCompartidas() {
		listaCuentasCompartidas.setItems(FXCollections.observableArrayList(controladorApp.getCuentasCompartidas()));
		configurarRenderizadoLista(listaCuentasCompartidas);
	}

	private void cargarCategorias(ComboBox<Categoria> combo) {
		combo.setItems(FXCollections.observableArrayList(controladorApp.getCategorias()));
		configurarRenderizadoCombo(combo);
	}

	private void cargarCategoriasFiltro() {
		var items = FXCollections.observableArrayList(controladorApp.getCategorias());

		// Añadir opción "Todas" al principio (usaremos null para representarla)
		items.add(0, null);

		filtroCategoriaPersonal.setItems(items);
		filtroCategoriaCompartida.setItems(items);

		configurarRenderizadoCombo(filtroCategoriaPersonal);
		configurarRenderizadoCombo(filtroCategoriaCompartida);

		// Seleccionar "Todas" por defecto al inicio
		filtroCategoriaPersonal.getSelectionModel().selectFirst();
		filtroCategoriaCompartida.getSelectionModel().selectFirst();
	}

	private void configurarTablaPersonal() {
		configurarColumnaFecha(colFechaPersonal);
		colCantidadPersonal.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
		configurarColumnaTexto(colCategoriaPersonal, "categoria");
	}

	private void configurarTablasCompartidas() {
		configurarColumnaTexto(colMiembro, "nombre");
		configurarColumnaSaldo(colSaldo);
		configurarColumnaFecha(colFechaCuenta);
		colCantidadCuenta.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

		configurarColumnaTexto(colCategoriaCuenta, "categoria");
		configurarColumnaTexto(colPagadorCuenta, "pagadoPor");

		configurarRenderizadoCombo(comboPagador);
	}

	private <T> void configurarColumnaFecha(TableColumn<T, LocalDate> columna) {
		// Asignamos el valor de la propiedad "fecha"
		columna.setCellValueFactory(new PropertyValueFactory<>("fecha"));

		// Asignamos el formato visual
		columna.setCellFactory(col -> new TableCell<>() {
			@Override
			protected void updateItem(LocalDate item, boolean empty) {
				super.updateItem(item, empty);
				if (empty || item == null) {
					setText(null);
				} else {
					setText(item.format(DATE_FORMATTER));
				}
			}
		});
	}

	private <T, S> void configurarColumnaTexto(TableColumn<T, S> columna, String nombrePropiedad) {
		columna.setCellValueFactory(new PropertyValueFactory<>(nombrePropiedad));

		columna.setCellFactory(col -> new TableCell<>() {
			@Override
			protected void updateItem(S item, boolean empty) {
				super.updateItem(item, empty);
				// Si el objeto es null o la celda está vacía, no mostramos nada.
				// Si hay objeto, mostramos su toString() (que debería ser el nombre).
				setText((empty || item == null) ? null : item.toString());
			}
		});
	}

	private <T> void configurarRenderizadoCombo(ComboBox<T> combo) {
		Callback<ListView<T>, ListCell<T>> cellFactory = lv -> new ListCell<>() {
			@Override
			protected void updateItem(T item, boolean empty) {
				super.updateItem(item, empty);
				if (empty) {
					setText(null);
				} else if (item == null) {
					// Caso especial para cuando añadimos un null en los filtros
					setText("Todas");
				} else {
					setText(item.toString());
				}
			}
		};
		combo.setCellFactory(cellFactory);
		combo.setButtonCell(cellFactory.call(null));
	}

	private double leerCantidad(TextField campoTexto) {
		String texto = campoTexto.getText();

		Preconditions.checkArgument(texto != null && !texto.trim().isEmpty(),
				"El campo de cantidad no puede estar vacío.");

		return Double.parseDouble(texto);
	}

	private LocalDate leerFecha(DatePicker datePicker) {
		LocalDate fecha = datePicker.getValue();
		Preconditions.checkNotNull(fecha, "Por favor, selecciona una fecha.");
		Preconditions.checkArgument(!fecha.isAfter(LocalDate.of(2999, 12, 31)), "Fecha inválida.");
		return fecha;
	}

	private <T> T leerCombo(ComboBox<T> combo, String nombreCampo) {
		T valor = combo.getValue();
		Preconditions.checkNotNull(valor, "Por favor, selecciona " + nombreCampo + ".");
		return valor;
	}

	private CuentaCompartida obtenerCuentaSeleccionada() {
		CuentaCompartida c = listaCuentasCompartidas.getSelectionModel().getSelectedItem();
		Preconditions.checkNotNull(c, "Por favor, selecciona una cuenta de la lista de la izquierda.");
		return c;
	}

	private Gasto obtenerGastoSeleccionado(TableView<Gasto> tabla) {
		Gasto g = tabla.getSelectionModel().getSelectedItem();
		Preconditions.checkNotNull(g, "Por favor, selecciona un gasto de la tabla primero.");
		return g;
	}

	private void manejarExcepcion(Exception e) {
		if (e instanceof NumberFormatException) {
			DialogoUtils.mostrarInfo("Error de Formato", "La cantidad debe ser un número válido (ej: 10.50).", null);
		} else if (e instanceof IllegalArgumentException || e instanceof NullPointerException) {
			DialogoUtils.mostrarInfo("Datos incompletos o inválidos", e.getMessage(), null);
		} else {
			DialogoUtils.mostrarInfo("Error inesperado", "Ha ocurrido un error: " + e.getMessage(), null);
			e.printStackTrace();
		}
	}

	private <T> void configurarRenderizadoLista(ListView<T> lista) {
		lista.setCellFactory(lv -> new ListCell<>() {
			@Override
			protected void updateItem(T item, boolean empty) {
				super.updateItem(item, empty);
				setText((empty || item == null) ? null : item.toString());
			}
		});
	}

	private void configurarColumnaSaldo(TableColumn<Persona, Double> columna) {
		// 1. Obtener el valor
		columna.setCellValueFactory(cellData -> {
			Persona persona = cellData.getValue();
			CuentaCompartida cuenta = listaCuentasCompartidas.getSelectionModel().getSelectedItem();
			if (cuenta != null) {
				double saldo = controladorApp.consultarSaldo(cuenta, persona);
				return new SimpleObjectProperty<>(saldo);
			}
			return new SimpleObjectProperty<>(0.0);
		});

		// 2. Colores y formato
		columna.setCellFactory(col -> new TableCell<>() {
			@Override
			protected void updateItem(Double item, boolean empty) {
				super.updateItem(item, empty);
				if (empty || item == null) {
					setText(null);
					setStyle("");
				} else {
					setText(String.format("%.2f €", item));

					// Lógica visual
					if (item < 0)
						setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
					else if (item > 0)
						setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
					else
						setStyle("-fx-text-fill: black;");
				}
			}
		});
	}

//    private void mostrarAlerta(String titulo, String mensaje) {
//        Alert alert = new Alert(Alert.AlertType.INFORMATION);
//        alert.setTitle(titulo);
//        alert.setHeaderText(null);
//        alert.setContentText(mensaje);
//        alert.setResizable(true);
//        alert.showAndWait();
//    }

	private void mostrarAlertaErrores(List<String> listaErrores) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setTitle("Importación con Advertencias");
		alert.setHeaderText("Se han detectado problemas en " + listaErrores.size() + " líneas.");
		alert.setContentText("Los datos válidos se han importado. Despliega los detalles para ver los errores.");
		alert.setResizable(true);

		// 1. Convertimos la lista a un solo String con saltos de línea
		String textoErrores = String.join("\n", listaErrores);

		// 2. Creamos un TextArea (área de texto con scroll)
		TextArea textArea = new TextArea(textoErrores);
		textArea.setEditable(false); // Que no se pueda escribir
		textArea.setWrapText(false); // Que no corte las líneas largas

		// 3. Ajustes de tamaño para que se vea bien
		textArea.setMaxWidth(Double.MAX_VALUE);
		textArea.setMaxHeight(Double.MAX_VALUE);
		GridPane.setVgrow(textArea, Priority.ALWAYS);
		GridPane.setHgrow(textArea, Priority.ALWAYS);

		// 4. Metemos el TextArea en un contenedor
		GridPane expContent = new GridPane();
		expContent.setMaxWidth(Double.MAX_VALUE);
		expContent.add(new Label("Lista de errores:"), 0, 0);
		expContent.add(textArea, 0, 1);

		// 5. Lo asignamos como "contenido expandible" de la alerta
		alert.getDialogPane().setExpandableContent(expContent);

		alert.showAndWait();
	}

	@FXML
	public void cerrarAplicacion(ActionEvent event) {
		System.exit(0);
	}
}
