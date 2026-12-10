# MyPocket · Personal & shared expense manager

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![JavaFX](https://img.shields.io/badge/JavaFX-21-blue)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven)
![Patterns](https://img.shields.io/badge/Design%20patterns-Strategy%20%C2%B7%20Factory%20%C2%B7%20Adapter%20%C2%B7%20Repository-8A2BE2)

MyPocket is a desktop app for tracking **personal and shared expenses**, built by a team of three for the *Software Development Technologies* course at the University of Murcia. It has a **JavaFX graphical interface** and a **command-line mode**. It splits shared accounts equally or by percentage, works out who owes whom, raises alerts when you go over a spending limit, and imports bank movements from CSV.

> 🇪🇸 MyPocket es una aplicación de escritorio para gestionar gastos personales y compartidos, desarrollada en equipo para la asignatura de Tecnologías de Desarrollo de Software (Universidad de Murcia). Tiene interfaz gráfica en JavaFX y modo consola.

![Personal expenses](MyPocket/docs/im%C3%A1genes/capturas-programa/readme-gastos-personales.png)

## Features

- **Personal expenses**: register, edit and delete expenses with custom categories.
- **Shared accounts**: split each expense equally or by custom percentages, with an automatic debt calculation between members.
- **Filters and charts**: filter by date, category or name and view spending in tables and charts.
- **Spending alerts**: weekly or monthly limits, with notifications and a notification history.
- **CSV import**: import bank movements from external files.
- **Two interfaces**: a JavaFX GUI and a CLI mode for quick operations.
- **Local persistence** in JSON with Jackson.

## Screenshots

| Shared account and balances | Charts |
|---|---|
| ![Shared account](MyPocket/docs/im%C3%A1genes/capturas-programa/readme-cuenta-compartida.png) | ![Charts](MyPocket/docs/im%C3%A1genes/capturas-programa/readme-informes-graficos.png) |
| **Spending alerts** | **CLI mode** |
| ![Alerts](MyPocket/docs/im%C3%A1genes/capturas-programa/ventana-principal-alertas.png) | ![CLI](MyPocket/docs/im%C3%A1genes/capturas-programa/cli-menu.png) |

## Design

The app follows **MVC** with a controller (`ControladorLogicaNegocio`) that separates the JavaFX views from the domain, and applies several design patterns:

| Pattern | Where |
|---|---|
| **Strategy** | Time strategies (`EstrategiaSemanal`, `EstrategiaMensual`) and pluggable filters (`IFiltro`) |
| **Factory Method + Adapter** | `FactoriaImportadores` creates the right importer; `ImportadorCSV` adapts raw files to domain objects |
| **Repository** | `IRepositorio*` interfaces with JSON implementations, so the domain does not know about storage |
| **Singleton** | Single access point for the business controller and configuration |
| **GRASP** | Controller, Creator, Information Expert |

```text
MyPocket/src/main/java/umu/tds/
├── app/           # Launcher (GUI or CLI), configuration
├── dominio/       # Expenses, accounts, categories, alerts
├── controlador/   # Business controller (MVC)
├── vista/         # JavaFX controllers + FXML views
├── cli/           # Command-line mode
├── estrategia/    # Strategy pattern (weekly/monthly)
├── filtros/       # Expense filters
├── importacion/   # Factory + CSV adapter
└── persistencia/  # Repositories (JSON)
```

## Getting started

**Requirements:** JDK 21 and Maven 3.9+. JavaFX is downloaded by Maven.

```bash
cd MyPocket
mvn javafx:run                         # Graphical interface
mvn javafx:run -Djavafx.args="cli"     # Command-line mode
```

Sample data is loaded from `MyPocket/datos/datos_globales.json`. There is also an example CSV file to try the import feature (`MyPocket/datos/EjemploDatosGasto.csv`).

## Documentation

1. [Domain class diagram](MyPocket/docs/1-diagrama-de-clases.md)
2. [User stories](MyPocket/docs/2-historias-de-usuario.md)
3. [Interaction diagram](MyPocket/docs/3-diagrama-de-interacci%C3%B3n.md)
4. [Architecture and design decisions](MyPocket/docs/4-arquitectura-aplicacion-y-decisiones-dise%C3%B1o.md)
5. [Design patterns](MyPocket/docs/5-explicaci%C3%B3n-patrones-de-dise%C3%B1o-usados.md)
6. [User manual](MyPocket/docs/6-manual-de-usuario.md)

## Team

- **Carlos Pérez Pérez** · [@carlos-umu](https://github.com/carlos-umu)
- **Andrés Marín Pérez** · [@AM4RIN](https://github.com/AM4RIN)
- **Pablo Meroño Herranz** · [@Pablomh05](https://github.com/Pablomh05)
