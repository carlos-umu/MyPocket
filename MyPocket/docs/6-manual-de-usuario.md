# Manual de Usuario: Gestión de Gastos

Bienvenido al manual de usuario de la aplicación de **Gestión de Gastos**. Este documento explica en profundidad cómo utilizar las funcionalidades del sistema para optimizar tus finanzas personales y grupales.


---

## 1. Ventana Inicial y Ventana Principal

Al iniciar la aplicación, serás recibido por la pantalla de bienvenida.

**Pantalla de Acceso**
Punto de entrada donde se inicializa el sistema y se cargan tus datos de usuario.
![Ventana Inicial](imágenes/capturas-programa/ventana-inicial.png)

Al pulsar el botón "Iniciar" accederás a la pantalla principal. 

**Pantalla Principal**
Aquí dispondrás de una visión integral de tus gastos, cuentas de gasto, categorías, notificaciones y todo lo necesario para administrarlos.
![Ventana Principal](imágenes/capturas-programa/ventana-principal-personal.png)

### Pestaña Mis Gastos Personales
En esta sección puedes crear, leer, modificar y borrar tus gastos:

**1. Formulario de Registro de Nuevo Gasto**
En la parte superior dispones de una zona para introducir los detalles (importe, concepto, fecha) de tus gastos personales.
![Gastos Personales](imágenes/capturas-programa/registrar-gasto-pers.png)

**2. Confirmación de Gasto Guardado Exitosamente**
Si se ha registrado el gasto correctamente, verás un mensaje de confirmación que garantiza que los datos se han almacenado correctamente en el sistema.
![Gastos Personales](imágenes/capturas-programa/gasto-personal-registrado.png)

**3. Edición de un Registro**
Permite modificar cualquier dato de un gasto previamente guardado si cometiste un error al introducirlo o quieres cambiarlo. Para ello debes seleccionar el gasto en la tabla, introducir en la zona de Editar Gasto Personal (parte inferior) los nuevos datos y pulsar el botón Editar Gasto.
![Gastos Personales](imágenes/capturas-programa/editando-gasto-pers.png)

**4. Eliminación de un Registro**
También dispones de una opción para borrar permanentemente un registro que ya no es necesario o fue creado por error. Para ello debes seleccionar el gasto en la tabla y posteriormente pulsar el botón Eliminar Gasto en la parte inferior.
![Gastos Personales](imágenes/capturas-programa/eliminando-gasto-pers.png)

**5. Confirmación de Borrado**
Para asegurarte de que el gasto se ha eliminado, dispones de un mensaje de seguridad que verifica que la eliminación se ha completado sin incidencias.
![Gastos Personales](imágenes/capturas-programa/gasto-eliminado.png)

### Personalización de Categorías
El sistema permite la creación de categorías de gasto personalizadas para adaptar la aplicación a tus necesidades, pudiendo organizar y filtrar de una mejor manera los gastos.

**Acceso al Gestor de Categorías**
Para crear o eliminar una categoría dispones del botón Editar ubicado en la barra de herramientas superior. Al darle a Gestionar Categorías... se abrirá una ventana emergente con las categorías existentes y las opciones correspondientes.
![Menú Editar](imágenes/capturas-programa/como-crear-categorias-boton.png)

**Panel de Creación y Eliminación de Categorías**
Interfaz sencilla para añadir nuevas categorías personalizadas o eliminar las existentes. Cabe destacar que no se pueden borrar las categorías predeterminadas ni las que tienen gastos asociados. Para añadir una categoría simplemente introduce su nombre en el cuadro de texto inferior de la ventana de gestión y pulsa el botón Añadir. Para eliminar una categoría selecciónala y pulsa en Eliminar Seleccionada.
![Menú Editar](imágenes/capturas-programa/ventana-gestion-categorias.png)

---

### Menú de Archivo e Importación
La aplicación dispone de una herramienta de importación de gastos de fuentes externas para no tener que introducir los datos de gastos de otras fuentes a mano y así ahorrarte tiempo y trabajo. Desde el menú superior, accede a la herramienta de **Importación** para cargar datos desde fuentes externas.

**Ubicación de la Herramienta de Importación**
Acceso rápido en el menú superior "Archivo" para abrir la ventana de importación de datos.
![Menú Archivo](imágenes/capturas-programa/como-importar.png)

**Selección de Fichero de Origen**
Al pulsar el botón Importar Gastos se abrirá el explorador de archivos para que puedas seleccionar el fichero a importar en la ruta deseada.
![Menú Archivo](imágenes/capturas-programa/ventana-importacion.png)

**Importación Completada con Éxito**
Si se han importado todos los datos del fichero correctamente, te aparecerá un mensaje de información confirmándolo. 
![Menú Archivo](imágenes/capturas-programa/importacion-correcta.png)

**Importación con errores**

En caso de que haya algún error, saltará una alerta mostrando los problemas que han habido en la importación. Si se trata de alguna línea incorrecta en el fichero de importación, se importarán los datos del resto de líneas para evitar que por algún puntual error de formato no se pueda importar nada. Además, se mostrarán en un mensaje las líneas con formato incorrecto para que puedan ser corregidas o importadas más tarde.
![Menú Archivo](imágenes/capturas-programa/importacion-incorrecta.png)

---

## 2. Gestión de Cuentas Compartidas

La aplicación facilita la administración de gastos grupales (viajes, convivencias, eventos,...) con reparto equitativo de los gastos entre todos los miembros o personalizado para cada miembro mediante la pestaña de **Cuentas Compartidas** situada en la parte superior  izquierda a continuación de la pestaña de gastos personales.

### Creación de Cuentas compartidas
**Ventana de Creación de Cuentas Compartidas**
Para crear una cuenta compartida debemos pulsar en el menú "Cuentas" y nos aparecerá la opción "Crear Cuenta Compartida...", la cual abrirá la ventana donde introduciremos los datos para crearla.
![Menú Cuentas](imágenes/capturas-programa/crear-cuenta-comp-boton.png)

**Opción 1: Cuenta de Reparto Equitativo**
Tipo de Cuenta Compartida donde el total de los gastos se reparte de manera equitativa entre cada uno de los miembros. Para crear la cuenta se debe añadir un nombre y al menos un miembro (escribiendo dichos datos en los campos correspondientes), seleccionando el reparto "Equitativo" en la parte inferior y pulsando el botón "Crear Cuenta".
![Menú Cuentas](imágenes/capturas-programa/crear-cuenta-equitativa.png)

**Opción 2: Cuenta de Reparto por Porcentajes**
Modelo flexible donde asignas un porcentaje específico de responsabilidad financiera a cada miembro. Este tipo de cuenta se crea igual pero se deben definir los porcentajes abajo para cada miembro introduciéndolos por teclado. Cabe destacar que deben sumar 100 para poder crear la cuenta.
![Menú Cuentas](imágenes/capturas-programa/crear-cuenta-porctj.png)

**Validación de Datos (porcentajes deben sumar 100)**
![Menú Cuentas](imágenes/capturas-programa/porcentajes-incorrectos.png)

### Funcionalidad en Cuentas Compartidas
Una vez creada la Cuenta Compartida, puedes gestionarla desde la pestaña superior "Cuentas Compartidas".

**Selección de una Cuenta Compartida**
En la parte izquierda de dicha pestaña, se ubica un menú desplegable para seleccionar una cuenta compartida específica.
![Cuentas Compartidas](imágenes/capturas-programa/seleccion-cuenta-compartida.png)

**Información de la Cuenta Compartida seleccionada**
Una vez seleccionada una cuenta podremos ver en la parte derecha toda su información: miembros, gastos y balance de cada miembro (positivo en verde y negativo en rojo).
![Cuentas Compartidas](imágenes/capturas-programa/ventana-principal-compartidas.png)

### Registro y Balance

**Historial de Transacciones de la Cuenta Compartida**
Más detalladamente en esta zona tenemos varios campos, uno de estos es el historial de transacciones de la cuenta compartida donde se ve para cada registro de un gasto, su fecha, categoría, importe y persona que lo pagó.
![Cuentas Compartidas](imágenes/capturas-programa/varios-gastos-cuenta-comp.png)

**Gestión de Gastos Compartidos**
En la parte inferior de esta pestaña tenemos el formulario para añadir/editar/eliminar un gasto en el grupo, especificando quién pagó y el concepto. Se realiza de la misma forma que en la pestaña personal.
![Cuentas Compartidas](imágenes/capturas-programa/guardando-gasto-compartido.png)

**Cálculo Automático de Deudas**
Como hemos dicho antes, el sistema se encarga de determinar automáticamente los balances ("quién debe a quién") en función del reparto establecido en la cuenta. 
![Cuentas Compartidas](imágenes/capturas-programa/calculo-deudas-cuenta-comp.png)

---

## 3. Alertas y Notificaciones

El sistema también permite establecer Alertas (límites de gasto mensuales o semanales) que generarán notificaciones si se excede el presupuesto fijado, para poder controlar la economía personal de una mejor manera.

### Configuración de Alertas
**Acceso al Panel de Alertas**
El botón de acceso a la configuración de tus límites de gasto y alertas se encuentra en el menú editar como se puede apreciar en la foto. 
![Menú Editar](imágenes/capturas-programa/como-gestionar-alertas-boton.png)

**Creación de Alerta (Mensual/Semanal)**
Una vez pulsado el botón "Gestionar Alertas", se abrirá una ventana auxiliar que permite crear o eliminar dichas alertas temporales. Para ello se debe seleccionar el periodo (Semanal o Mensual), escribir en el cuadro Límite el límite de gasto para dicho periodo, seleccionar una categoría y pulsar en "Crear Alerta".
![Menú Editar](imágenes/capturas-programa/ventana-gestion-alertas.png)

### Seguimiento
El programa te permite también revisar el historial de notificaciones para identificar cuándo y dónde excediste tu presupuesto fijado por las Alertas.

**Centro de Notificaciones**
Esto lo podrás comprobar en la pestaña "Historial de notificaciones" ubicada en la parte superior de la ventana principal. Para cada Alerta aparece la cuenta de gasto asociada, la fecha cuando se superó el límite y una descripción de la notificación.
![Historial de Notificaciones](imágenes/capturas-programa/ventana-principal-alertas.png)

---

## 4. Filtrado, Visualización y Salida

Para que puedas interpretar de una manera mas sencilla los gastos, el sistema contiene herramientas de filtrado y representación gráfica.

**Aplicación de Filtros en Gastos Personales**
Herramienta para filtrar la lista de gastos de la cuenta personal por un rango de fechas y/o una categoría específica. Para filtrar, selecciona un filtro concreto y pulsa el botón "Aplicar". Para eliminar los filtros, pulsa el botón "Limpiar".
![Gastos Personales](imágenes/capturas-programa/filtro-personal.png)

**Filtrado en Cuentas Compartidas**
Funcionalidad totalmente equivalente a la anterior pero aplicada en la pestana "Cuentas Compartidas"
![Cuentas Compartidas](imágenes/capturas-programa/filtrar-cuenta-comp.png)

**Visualización Gráfica (Desglose por Categorías)**
Otra forma de interpretar los gastos que nos ofrece la aplicación es mediante diagramas de barras y de tarta. Para ello, únicamente debes pulsar la tercera pestaña superior "Informes (Gráficos)" y podrás analizar por Categorías los gastos tanto de la cuenta personal como de todas las cuentas compartidas.
![Informes y Gráficos](imágenes/capturas-programa/ventana-principal-graficos.png)

**Cierre de la Aplicación**
Por último, en la versión gráfica del programa, se incluye un botón "Salir" dentro del menú superior "Archivo" para poder cerrar el programa de manera segura y persistente.
![Menú Archivo](imágenes/capturas-programa/salir-boton.png)

---

## 5. Línea de Comandos (CLI)

El sistema también ofrece una interfaz de terminal para registrar/modificar/eliminar gastos tecleando. Se abre mediante el argumento "cli".

**Menú Principal de la Interfaz CLI**
Lista de comandos disponibles al iniciar el modo terminal para usuarios avanzados.

![Línea de Comandos](imágenes/capturas-programa/cli-menu.png) 

**Consulta de Estado de las Cuentas (Modo Texto)**
Muestra en texto plano el balance actual de las cuentas compartidas registradas en el sistema.

![Línea de Comandos](imágenes/capturas-programa/cli-ver-cuenta.png)

**Ejecución de Comando de Registro**
Ejemplo de sintaxis para introducir un nuevo gasto compartido en el modo consola.
![Línea de Comandos](imágenes/capturas-programa/cli-registrar-gasto.png)



![Línea de Comandos](imágenes/capturas-programa/cli-registrar-gasto-2.png) 



**Gestión de Errores de Usuario en modo terminal**

![Línea de Comandos](imágenes/capturas-programa/cli-error-usuario.png)

**Cierre de Sesión en modo terminal**
Comando específico para terminar la ejecución del programa desde la terminal de forma correcta.

![Línea de Comandos](imágenes/capturas-programa/cli-salir.png)

