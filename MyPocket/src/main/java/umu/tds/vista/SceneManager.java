package umu.tds.vista;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

import com.google.common.base.Preconditions;

public class SceneManager {

	private static final String VENTANA_CUENTAS_COMP = "VentanaCrearCuentaComp.fxml";
	private static final String VENTANA_ALERTAS = "VentanaGestionAlertas.fxml";
	private static final String VENTANA_CATEGORIAS = "VentanaGestionCategorias.fxml";
	private static final String VENTANA_INICIAL = "VentanaInicial.fxml";
	private static final String VENTANA_PRINCIPAL = "VentanaPrincipal.fxml";
	private static final String PAQUETE_VISTA = "/umu/tds/vista/";

	private static SceneManager instancia;
	private Stage stage;
	private Scene escenaActual;

	private SceneManager() {
	}

	public static SceneManager getInstancia() {
		if (instancia == null) {
			instancia = new SceneManager();
		}
		return instancia;
	}

	public void inicializar(Stage pantallaInicial) {
		this.stage = pantallaInicial;
	}

	/**
	 * Abre una ventana modal bloqueante.
	 * 
	 * @param rutaFXML La ruta al archivo .fxml (ej: "/umu/tds/vista/Archivo.fxml")
	 * @param titulo   El título de la ventana.
	 * @param owner    La ventana padre (para bloquearla).
	 * @return true si se abrió correctamente, false si hubo error.
	 */
	public boolean abrirVentanaEmergente(String titulo, Window owner, String fxml) {
		try {
			Preconditions.checkNotNull(owner, "La ventana padre no puede ser null");
			FXMLLoader loader = new FXMLLoader(getClass().getResource(PAQUETE_VISTA + fxml));
			Parent root = loader.load();

			Stage stage = new Stage();
			stage.setTitle(titulo);
			stage.setScene(new Scene(root));
			stage.initModality(Modality.WINDOW_MODAL);
			stage.initOwner(owner);

			// showAndWait bloquea la ejecución aquí hasta que se cierra la ventana
			stage.showAndWait();
			return true;

		} catch (IOException | NullPointerException e) {
			e.printStackTrace();
			return false;
		}
	}

	public void abrirVentana(String titulo, String fxml) {
		try {
			Parent root = loadFXML(PAQUETE_VISTA + fxml);

			if (escenaActual == null) {
				// Solo creamos la escena la primera vez
				escenaActual = new Scene(root);
				stage.setScene(escenaActual);
				stage.setTitle(titulo);
			} else {
				escenaActual.setRoot(root);
			}

			if (!stage.isShowing()) {
				stage.setMaximized(true);
				stage.show();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Cambia la escena de la ventana actual por una nueva (Navegación).
	 * 
	 * @param rutaFXML Ruta del archivo FXML.
	 * @param stage    La ventana (Stage) donde se realizará el cambio.
	 * @param titulo   Nuevo título para la ventana.
	 * @return true si el cambio fue exitoso.
	 */
	public boolean cambiarAPantallaPrincipal() {
		try {
			Preconditions.checkNotNull(escenaActual, "La escena actual es null.");
			Preconditions.checkNotNull(stage, "El stage es null.");

			Parent root = loadFXML(PAQUETE_VISTA + VENTANA_PRINCIPAL);

			escenaActual.setRoot(root);
			// stage.show();
			return true;

		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}
	}

	private Parent loadFXML(String ruta) throws IOException {
		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(ruta));
		return fxmlLoader.load();
	}

	public void abrirVentanaInicial(String titulo) {
		abrirVentana(titulo, VENTANA_INICIAL);
	}

	public void abrirVentanaPrincipal(String titulo) {
		abrirVentana(titulo, VENTANA_PRINCIPAL);
	}

	public boolean abrirVentanaCuentas(String titulo, Window owner) {
		return abrirVentanaEmergente(titulo, owner, VENTANA_CUENTAS_COMP);
	}

	public boolean abrirVentanaCategorias(String titulo, Window owner) {
		return abrirVentanaEmergente(titulo, owner, VENTANA_CATEGORIAS);
	}

	public boolean abrirVentanaAlertas(String titulo, Window owner) {
		return abrirVentanaEmergente(titulo, owner, VENTANA_ALERTAS);
	}

	public Stage getStage() {
		return stage;
	}

	public Scene getEscenaActual() {
		return escenaActual;
	}

}