#  Gestión de Gastos

## 👥 Equipo de desarrollo
- **Carlos Pérez Pérez** (carlos.p.p@um.es) grupo 1.2
- **Andrés Marín Pérez** (andres.m.p@um.es) grupo 1.2
- **Pablo Meroño Herranz** (pablo.meronoh@um.es) grupo 1.2

---

## 🧾 Descripción del proyecto
**Gestión de Gastos** es una aplicación de escritorio desarrollada en **JavaFX** que permite registrar, visualizar y controlar los **gastos personales y compartidos** de los usuarios.

La aplicación ofrece tanto una **interfaz gráfica intuitiva** como una **línea de comandos básica** para realizar las operaciones esenciales de gestión de gastos.

El objetivo principal es **ayudar al usuario a organizar sus finanzas**, controlar sus hábitos de gasto y compartir cuentas con otras personas sin necesidad de cálculos manuales.

---

## 📖 Documentacion del proyecto
1.  [Diagrama de clases del dominio](GestionGastos/docs/1-diagrama-de-clases.md)
2.  [Historias de usuario](GestionGastos/docs/2-historias-de-usuario.md)
3.  [Diagrama de interacción](GestionGastos/docs/3-diagrama-de-interacción.md)
4.  [Arquitectura y decisiones de diseño](GestionGastos/docs/4-arquitectura-aplicacion-y-decisiones-diseño.md)
5.  [Patrones de diseño usados](GestionGastos/docs/5-explicación-patrones-de-diseño-usados.md)
6.  [Manual de usuario](GestionGastos/docs/6-manual-de-usuario.md)

---

## 🚀 Cómo ejecutar el proyecto

Este proyecto utiliza **JavaFX**, por lo que requiere una configuración específica de los argumentos de la Máquina Virtual (VM Arguments) para incluir las librerías gráficas necesarias.

### Requisitos previos
- **Java JDK** (versión 11 o superior).
- **JavaFX SDK** (versión compatible con tu JDK, por ejemplo 21.0.9).
- **Eclipse IDE** (o cualquier IDE compatible con Maven).

### Configuración en Eclipse

Para ejecutar la aplicación, debes crear una **Run Configuration** en Eclipse:

1. Haz clic derecho sobre la clase principal (`Launcher`) > `Run As` > `Run Configurations...` seleccionando `Java Application`
2. Ve a la pestaña **Arguments**.
3. En la sección **VM arguments**, debes pegar la siguiente línea (asegúrate de ajustar la ruta a donde tengas descargado tu JavaFX SDK):

    --module-path "C:\Program Files (x86)\javafx-sdk-21.0.9\lib" --add-modules javafx.controls,javafx.fxml

**Importante:**  
Sustituye la ruta `"C:\Program Files (x86)\javafx-sdk-21.0.9\lib"` por la ubicación real donde descomprimiste el SDK de JavaFX en tu ordenador.

---

## ▶️ Modos de ejecución
Como hemos dicho antes, la clase principal de la aplicación es `Launcher`, por lo que debemos añadir los argumentos en dicha clase.

La aplicación cuenta con dos modos de funcionamiento que se seleccionan escribiendo (o dejando vacío) el campo **Program arguments** en la misma pestaña de configuración:

#### 🖥️ 1. Modo Gráfico (GUI) – Por defecto
Es el modo estándar para visualizar cuentas, tablas, gráficos, etc.

- **Program arguments:** (Dejar este campo vacío)
- **Acción:** Abre el programa en modo gráfico.

#### ⌨️ 2. Modo Consola (CLI)
Permite realizar operaciones básicas (registro y consulta rápida) mediante comandos de texto.

- **Program arguments:** `cli`
- **Acción:** Abre el programa en modo terminal.
