# Informe de Examen T2 - Pruebas de Software

**Alumno:** Freddy Penagos
**Curso:** Pruebas de Software
**Evaluación:** Segunda Evaluación (T2)

---

## Pregunta 1: Registro de clientes (ParaBank)

### Escenarios implementados
*   Registro exitoso con generación de usuario aleatorio.
*   Validaciones del formulario (nombre vacío, SSN vacío, contraseñas distintas).

### Evidencias de ejecución
![Captura de la consola P1](P1_Consola.png)
![Reporte de Serenity P1](P1_Reporte.png)

**Resultado:** Todos los tests de registro pasaron en verde (BUILD SUCCESS).

---

## Pregunta 2: Apertura de cuentas y transferencia de fondos

### Escenarios implementados
*   Apertura de cuenta de ahorros.
*   Transferencia de fondos entre cuentas usando la memoria del actor (`remember` y `recall`).

### Evidencias de ejecución
![Captura de la consola P2](P2_Consola.png)
![Reporte de Serenity P2](P2_Reporte.png)

**Resultado:** Todos los tests de cuentas y transferencias pasaron en verde.

---

## Pregunta 3: Pago de servicios (Bill Pay)

### Escenarios implementados
*   Pago exitoso a dos beneficiarios (Luz del Sur y Sedapal) usando Scenario Outline.
*   Validación de cuentas que no coinciden.

### Evidencias de ejecución
![Captura de la consola P3](P3_Consola.png)
![Reporte de Serenity P3](P3_Reporte.png)

**Resultado:** Todos los tests de pagos pasaron en verde.

---

## Prueba Final General

Se ejecutó el comando `mvn clean verify` sin filtros y **todos los escenarios (9 en total) pasaron en verde**.

![Captura General de la Consola](T2_Final_Consola.png)
![Reporte General de Serenity](T2_Final_Reporte.png)
