

![Diagrama del Dominio](imágenes/diagramas/DiagramaDeDominio.png)

# Lectura de Cardinalidades y Relaciones

## 1. Relación Cuenta - Gasto (Composición)
* **1 Cuenta contiene 0..* Gastos:** Una cuenta puede estar vacía o contener múltiples gastos.
* **1 Gasto pertenece a 1 Cuenta:** Todo gasto debe estar asociado obligatoriamente a una única cuenta (si la cuenta desaparece, el gasto también).

## 2. Relación CuentaCompartida - Persona (Agregación)
* **1 CuentaCompartida tiene 1..* Personas:** Una cuenta compartida debe tener al menos un miembro para existir.
* **1 Persona pertenece a 1..* CuentasCompartidas:** En este diseño, una persona registrada está vinculada a al menos una cuenta compartida.

## 3. Relación Gasto - Categoría (Asociación)
* **1 Gasto tiene 1 Categoría:** Todo gasto debe tener obligatoriamente una categoría asignada.
* **1 Categoría clasifica 0..* Gastos:** Una categoría puede estar asignada a múltiples gastos o a ninguno.

## 4. Relación Gasto - Persona (Asociación 'pagadoPor')
* **1 Gasto es pagado por 0..1 Persona:** En cuentas personales, el pagador no se especifica (0). En compartidas, lo paga una persona específica (1).
* **1 Persona paga 0..* Gastos:** Una persona puede haber pagado muchos gastos o ninguno.

## 5. Relación Alerta - Estrategia (Asociación)
* **1 Alerta usa 1 Estrategia:** Cada alerta tiene definida una única regla temporal (semanal o mensual) para su funcionamiento.

## 6. Relación Notificación - Alerta (Asociación)
* **1 Notificación referencia a 1 Alerta:** Cada mensaje de notificación proviene de una alerta concreta.
* **1 Alerta genera 0..1 Notificación:** Una alerta puede no haber saltado nunca (0) o tener una notificación activa ya mostrada (1).
