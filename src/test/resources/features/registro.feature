# language: es
Característica: Registro de nuevos clientes en ParaBank
  Para poder operar en el banco
  Como un nuevo cliente
  Quiero registrarme en la plataforma

  @registro @smoke
  Escenario: Registro exitoso de un nuevo cliente
    Dado que Ana está en la página de registro de ParaBank
    Cuando se registra con los siguientes datos:
      | nombre          | Ana                  |
      | apellido        | Perez                |
      | direccion       | Av. Siempre Viva 123 |
      | ciudad          | Lima                 |
      | estado          | Lima                 |
      | codigoPostal    | 15001                |
      | telefono        | 999888777            |
      | ssn             | 123456789            |
      | usuario         | (dinamico)           |
      | clave           | Segura123            |
      | confirmacion    | Segura123            |
    Entonces debería ver el título "Welcome (dinamico)"
    Y debería ver el mensaje "Your account was created successfully. You are now logged in."

  @registro @validaciones
  Esquema del escenario: Validaciones del formulario de registro
    Dado que Ana está en la página de registro de ParaBank
    Cuando intenta registrarse con los siguientes datos:
      | nombre          | <nombre>          |
      | apellido        | Perez             |
      | direccion       | Av. Siempre Viva  |
      | ciudad          | Lima              |
      | estado          | Lima              |
      | codigoPostal    | 15001             |
      | telefono        | 999888777         |
      | ssn             | <ssn>             |
      | usuario         | (dinamico)        |
      | clave           | <clave>           |
      | confirmacion    | <confirmacion>    |
    Entonces debería ver el mensaje de error "<mensajeError>"

    Ejemplos:
      | nombre | ssn       | clave     | confirmacion | mensajeError                        |
      |        | 123456789 | Segura123 | Segura123    | First name is required.             |
      | Ana    |           | Segura123 | Segura123    | Social Security Number is required. |
      | Ana    | 123456789 | Segura123 | Diferente123 | Passwords did not match.            |