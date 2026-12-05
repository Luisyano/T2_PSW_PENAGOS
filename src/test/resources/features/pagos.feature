@pagos
Feature: Pago de servicios en ParaBank

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pago exitoso a un beneficiario
    When realiza un pago de servicios a:
      | nombre          | <beneficiario> |
      | direccion       | Av. Principal  |
      | ciudad          | Lima           |
      | estado          | Lima           |
      | codigoPostal    | 15001          |
      | telefono        | 999888777      |
      | cuenta          | 12345          |
      | verificarCuenta | 12345          |
      | monto           | <monto>        |
    Then debería ver el título de pago "Bill Payment Complete"
    And debería ver el mensaje de pago "Bill Payment to <beneficiario> in the amount of $<montoFormateado> from account"

    Examples:
      | beneficiario | monto | montoFormateado |
      | Luz del Sur  | 120.5 | 120.50          |
      | Sedapal      | 45    | 45.00           |

  @validaciones
  Scenario: Cuentas que no coinciden
    When intenta pagar un servicio con cuentas distintas
    Then debería ver el mensaje de error de pago "The account numbers do not match."