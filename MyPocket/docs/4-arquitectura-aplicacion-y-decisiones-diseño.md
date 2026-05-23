## 4. Arquitectura y Decisiones de Diseño

### 4.1. Estilo Arquitectónico: MVC y Arquitectura en Capas
La aplicación sigue el principio de diseño de **Modelo-Vista-Controlador (MVC)**, estructurada en capas para garantizar una clara separación de responsabilidades y facilitar el mantenimiento del software:

* **Capa de Dominio (Modelo):** Contiene la lógica de negocio pura y los objetos de datos (`Gasto`, `Cuenta`, `Categoria`, `Alerta`, etc.). Se ha priorizado el uso de interfaces (`IEstrategiaTemporal`, `IFiltro`) para permitir la extensión de funcionalidades sin modificar el código existente, cumpliendo con el **Principio Abierto/Cerrado**.

* **Capa de Vista:** Implementada de forma dual. El sistema soporta tanto una **Interfaz Gráfica (JavaFX)** basada en archivos FXML, como una **Interfaz de Línea de Comandos (CLI)**. Ambas capas son totalmente independientes entre sí y se comunican con el sistema a través del controlador.

* **Capa de Control:** Actúa como una fachada (Patrón **Fachada**). La clase `ControladorLogicaNegocio` centraliza la coordinación de las operaciones, desacoplando la interfaz de usuario de la lógica interna y la complejidad de los repositorios. A pesar de esta centralización, **se respeta el patrón Experto en Información**, ya que el controlador evita convertirse en una "Clase Dios"; actúa meramente como orquestador, **delegando la ejecución de la lógica de negocio** (cálculos, validaciones internas, filtrados) a las entidades del dominio (`Cuenta`, `Alerta`, `Categoría`,...) que poseen los datos necesarios.

* **Capa de Persistencia:** Gestiona el almacenamiento persistente en formato **JSON** mediante la librería *Jackson*. Se utiliza un **Servicio de Persistencia** único que garantiza la integridad de los datos y centraliza las operaciones de lectura/escritura en el sistema de ficheros.

  

### 4.2. Decisiones de Diseño Relevantes

* **Patrón Singleton:** Se ha implementado en los repositorios y en el controlador principal. Esto asegura la existencia de una **única instancia global** que gestione el estado de la aplicación, evitando inconsistencias o duplicidad de datos en memoria.

* **Estructura de Repositorios:** La lógica de acceso a datos está dividida en repositorios especializados e independientes (Cuentas, Categorías, Alertas, etc.). Sin embargo, hemos decidido que el sistema utilice una clase contenedora denominada **TDSGestionGastos** que **agrupa todas las colecciones de la aplicación en un único objeto.** Esta decisión de diseño **permite serializar y deserializar toda la base de datos local en un único fichero JSON**, simplificando la gestión de archivos y asegurando la consistencia global de la información en cada guardado.

* **Estructura de Cuentas:** Como decisión de diseño de negocio, el sistema se ha estructurado para que el usuario disponga de **una única Cuenta Personal**, que centraliza su gestión privada de gastos, y la posibilidad de gestionar **múltiples Cuentas Compartidas**. Esta distinción permite que el controlador aplique reglas de negocio diferenciadas, como la verificación de alertas de presupuesto exclusiva para el ámbito personal, manteniendo la flexibilidad de colaborar en diversos grupos de gastos colectivos de forma simultánea.

* **Inyección de Dependencias y Configuración:** El sistema utiliza una clase abstracta `Configuracion` y su implementación concreta `ConfiguracionImpl`. Esta estructura permite cambiar el entorno de ejecución (rutas de archivos, formatos de importación) sin alterar la lógica de negocio. Para el arranque, se ha optado por una **inicialización perezosa (Lazy Load)** del controlador.

* **Patrón Estrategia e Introspección:** Las alertas y los filtros utilizan estrategias intercambiables. El sistema de alertas se instancia dinámicamente mediante **introspección de clases** (*Reflexión*), permitiendo añadir nuevas periodicidades (ej. Anual) simplemente creando la clase correspondiente en el paquete adecuado, eliminando la necesidad de modificar el código del controlador.

* **Robustez en la Importación (Patrón Adaptador + Factoría):** La creación de adaptadores para datos externos (como `ImportadorCSV`) se delega en una **`FactoriaImportadores`**. Esta decisión de diseño **facilita la futura incorporación de nuevos formatos de archivo** (como XML o Excel) de forma transparente para el resto de la aplicación. Cabe destacar que **de cara a la importación, para que un error en una línea o en unas pocas líneas del fichero de importación provoque la no importación de un largo fichero de gastos, hemos decidido importar todos los gastos correctos y mostrar al usuario las líneas del fichero inválidas**.

* **Mecanismo de Bloqueo (Lock File):** En la clase `Launcher` se ha implementado el uso de un **archivo de bloqueo** (`.lock`). Este mecanismo **impide que dos instancias del programa accedan simultáneamente al mismo fichero JSON, protegiendo la base de datos local contra corrupciones accidentales por concurrencia**.

* **Punto de Entrada Dinámico (Clase Launcher):** Para permitir la versatilidad del sistema, se ha implementado una **clase Launcher** que actúa como *Lanzador* de la aplicación. Esta clase **permite elegir el modo de ejecución mediante argumentos de inicio**:
  * **Modo Gráfico (GUI):** **Ejecución por defecto **que inicializa el ciclo de vida de **JavaFX **mediante `Application.launch(App.class, args)`.
  * **Modo Consola (CLI):** Activado mediante el **argumento `cli`**, instanciando la clase **ConsolaApp**`.
  * **Consistencia de Datos:** El `Launcher` garantiza que, **independientemente del modo elegido, se utilice la misma instancia del `ControladorLogicaNegocio`, asegurando que las reglas de negocio y los datos persistidos sean consistentes en ambas interfaces**.

* **Vigencia Exclusiva de Alertas:** Hemos decidido que las alertas semanales y mensuales funcionen únicamente para el **periodo específico en el que se activan**.
    * **Ejemplo:** Si el usuario activa una **alerta semanal** un **domingo**, esta **solo monitorizará los gastos de esa semana** (gastos cuyas fechas pertenecen a esa semana del lunes al domingo de ese año concreto). Los gastos del día siguiente (lunes de la nueva semana) no provocarán que salte la alerta aunque el usuario supere el límite, pues **su validez esta restringida exclusivamente a la semana de su creación**.



