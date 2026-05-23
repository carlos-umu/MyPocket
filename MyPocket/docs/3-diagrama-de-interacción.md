## 3. Diagrama de Interacción: Registrar Gasto Personal

Hemos seleccionado la historia de usuario **"Registrar un nuevo Gasto Personal"** para el diagrama de secuencia, ya que representa el flujo principal de la aplicación y atraviesa todas las capas de la arquitectura (Vista, Controlador, Modelo y Persistencia).

![Diagrama de Interacción](imágenes/diagramas/DiagramaDeInteraccion.png)

### Descripción del Flujo
El diagrama ilustra la comunicación síncrona entre los objetos para completar la operación:

1.  **Capa de Vista (`VentanaPrincipalController`):** Captura el evento del usuario, valida que los campos no sean nulos y delega la operación al controlador de negocio.
2.  **Capa de Control (`ControladorLogicaNegocio`):** Coordina el proceso. Recibe los datos primitivos y recupera la entidad `Cuenta` correspondiente.
3.  **Capa de Modelo y Patrón Creator:** * Se aplica el patrón **GRASP Creator**. La clase `Cuenta` es la responsable de instanciar (`new`) el objeto `Gasto`, ya que es quien lo contiene y gestiona. El Controlador **no** crea el gasto directamente, manteniendo un bajo acoplamiento.
4.  **Capa de Persistencia:** Una vez modificado el modelo en memoria, el controlador invoca al `RepositorioCuentas` para persistir los cambios en el sistema de ficheros mediante el `ServicioPersistencia`.
5.  **Post-procesado:** Antes de devolver el control, el sistema verifica automáticamente si se han superado los límites definidos (Alertas). Finalmente, la vista se actualiza (`refrescarTodo`) solo cuando la operación de negocio ha concluido con éxito.
