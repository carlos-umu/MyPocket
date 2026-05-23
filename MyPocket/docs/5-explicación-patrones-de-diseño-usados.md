# 5. Explicación de los patrones de diseño usados

## Introducción
En el desarrollo de este proyecto, hemos optado por la implementación de diversos patrones de diseño de software. La elección de estos patrones responde a la necesidad de desacoplar los distintos componentes del sistema, facilitar la extensión de nuevas funcionalidades (como nuevos métodos de importación o tipos de alertas) y asegurar una gestión eficiente de los recursos.

A continuación, se detalla cada uno de los patrones aplicados, justificando su uso dentro del dominio.

## 5.1. Patrón Modelo-Vista-Controlador (MVC)

### Descripción y Uso
Este es el patrón es la base de toda la aplicación. Se ha utilizado para separar la lógica de negocio (Modelo), la interfaz de usuario (Vista) y el flujo de control (Controlador). Esto permite que los cambios en la interfaz no afecten a la lógica de datos y viceversa.

* **Modelo:** Contiene las entidades del dominio y la lógica de negocio.
* **Vista:** Responsable de la representación visual de la información.
* **Controlador:** Gestiona la interacción del usuario y actualiza el modelo.

```text
/src/main
  ├── /java/umu/tds/dominio          (Entidades y lógica)
  ├── /resource/umu/tds/vista        (Interfaces gráficas y archivos .fxml)
  └── /java/umu/tds/controlador      (Clase que unifica la vista con el dominio)
```
## 5.2. Patrones GRASP

### Controlador

Hemos asignado la responsabilidad de manejar eventos a una clase controlador especifico. Esto evita que la Vista acceda al dominio y tenga un acoplamiento alto con la lógica de negocio. El controlador actúa como intermediario recibiendo peticiones de la interfaz grafica y delegando en los objetos del dominio correspondiente.

### Creador

Hemos asignado la responsabilidad de crear instancias de clases concretas a la clase que contiene o agrega las mismas, como dicta el patrón creador en las diapositivas de la asignatura.

Podemos verlo en:
```
public abstract class Cuenta {
	private List<Gasto> gastos; //La cuenta contiene la lista de gastos , 
                                //Por tanto es la encargada de crear , editar y eliminar gastos

    public Gasto agregarGasto(double cantidad, LocalDate fecha, Categoria cat, Persona pagador) {...}
    public void borrarGasto(Gasto gasto) {...}
    public void modificarGasto(Gasto g, double cant, LocalDate fecha, Categoria cat, Persona pagadoPor) {...}

}
```

### Experto

Este patrón es el encargado de que cada clase contenga solo la responsabilidad de la información que contiene.
Si necesitas filtrar los gasots de una cuenta, ¿quién tiene la lista de todos los gastos e ingresos? La clase Cuenta. Por tanto, ella es la "Experta" y debe tener el método filtarGastos().

## 5.3. Patrones Estrategia

Hemos usado el patrón Estrategia para dotar al sistema de flexibilidad a la hora de filtrar gastos. Dado que el usuario puede querer consultar sus gastos en diferentes marcos temporales(Semanal o mensual). Este patron nos permite encapsular la lógica de filtrado de fechas en diferentes clases.

Interfaz:

![Codigo interfaz Filtros](imágenes/capturas-patrones/InterfazFiltro.png)

Clase Concreta:

![Codigo clase FiltroFechas](imágenes/capturas-patrones/FiltroFechas.png)

Gracias a esto, se facilita la creacion de filtros futuros, simplemente creando una nueva clase que implemente la interfaz.

## 5.4. Patrón Adaptador (Adapter) y Método Factoría (Factory Method)

Para la funcionalidad de importacion de movimientos bancarios, hemos combinado dos patrones que permiten ser flexible ante nuevos formatos de archivo, sin modificar el código existente.

* **Método Factoria:** Utilizamos una FactoriaImportadores para instanciar el importador adecuado en tiempo de ejecución. Lo que permite añadir nuevos importadores en el futuro simplemente creando la clase correspondiente en el paquete correcto.

Clase FactoriaImportadores:

![Codigo clase FactoriaImportadores](imágenes/capturas-patrones/FactoriaImportadores.png)

* **Método Adaptador:** Definimos una interfaz común IImportadorGastos que el sistema comprende. Además, creamos clases concretas como ImportadorCSV, que actuan como adaptadores, cogen el fichero en crudo con el formato CSV en este caso y lo transforman en objetos del dominio(Gasto, categoria...).

Clase IImportadorGastos:

![Codigo clase IImportadorGastos](imágenes/capturas-patrones/InterfazImportadorGastos.png)

## 5.5. Patrón Repositorio (Repository)

Para abstraer la capa de acceso a datos, hemos utilizado el patrón Repository. Esto nos permite mediar entre el dominio y la capa de mapeo de datos, actuando como una colección de objetos en memoria. Gracias a esto, la lógica de negocio desconoce si los datos vienen de una base de datos SQL, un archivo local o una API externa. Es necesario implementar una interfaz general por cada clase del dominio, la cual , sera redefinida por cada clase especifica que se necesite, en este caso JSON.

Interfaz que contiene los métodos generales:
```
public interface IRepositorioCuentas {//Métodos que deben implementar las clases concretas
    void addCuenta(Cuenta cuenta);
    void removeCuenta(Cuenta cuenta);
    void updateCuenta(Cuenta cuenta);
    List<Cuenta> getAllCuentas();
    ...
}
```

## 5.6. Patrón Singleton
El patrón Singleton se ha empleado para garantizar que una clase tenga una única instancia y proporcionar un punto de acceso global a ella. En nuestro proyecto, esto es crítico para la gestión de la Conexión a la Base de Datos, evitando múltiples conexiones innecesarias que podrían saturar los recursos del sistema.

Se puede observar por ejemplo en el ControladorLogicaNegocio, ya que implementa la variable instancia, tiene un constructor vacio, y tiene un método getInstancia():
```
public class ControladorLogicaNegocio {
	
    private static ControladorLogicaNegocio instancia = null;
    private ControladorLogicaNegocio() {...}
    public static ControladorLogicaNegocio getInstancia() {
        if (instancia == null) {
            instancia = new ControladorLogicaNegocio();
        }
        return instancia;
    }
    ...
}
```
