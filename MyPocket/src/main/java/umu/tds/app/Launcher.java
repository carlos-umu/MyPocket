package umu.tds.app;

import umu.tds.cli.ConsolaApp;

public class Launcher {

	public static void main(String[] args) {

		try {
			// Para solo poder abrir una instancia del programa a la vez
			@SuppressWarnings("resource")
			var c = new java.io.RandomAccessFile(new java.io.File(System.getProperty("java.io.tmpdir"), "app_tds.lock"),
					"rw").getChannel();

			/*
			 * Si tryLock devuelve null, ya hay otra instancia -> Cerramos el que acabamos
			 * de abrir
			 */
			if (c.tryLock() == null)
				System.exit(0);

			// Arranca la app

			Configuracion configuracion = new ConfiguracionImpl();
			Configuracion.setInstancia(configuracion);

			// java -jar GestionGastos.jar cli
			if (args.length > 0 && args[0].equalsIgnoreCase("cli")) {
				// MODO TERMINAL
				new ConsolaApp().iniciar();
			} else { // java -jar GestionGastos.jar
				// MODO INTERFAZ GRÁFICA (JavaFX)
				App.main(args); // llama al JavaFX Application
			}

		} catch (Exception e) {
			e.printStackTrace();
			System.exit(0);
		}

	}
}
