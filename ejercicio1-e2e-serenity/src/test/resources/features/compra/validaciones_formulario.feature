# language: es
@validaciones
Característica: Validaciones del formulario de compra en Demoblaze
  Como dueño de la tienda
  Quiero que el formulario de compra solo acepte datos válidos
  Para no registrar órdenes incompletas o con datos de pago erróneos

  Antecedentes:
    Dado que el cliente abre la tienda Demoblaze
    Y agrega los siguientes productos al carrito
      | Samsung galaxy s6 |
    Y visualiza el carrito

  @negativo @campos-obligatorios
  Esquema del escenario: No se permite comprar sin <caso>
    Cuando intenta comprar con nombre "<nombre>" y tarjeta "<tarjeta>"
    Entonces el sistema muestra la alerta "Please fill out Name and Creditcard."
    Y la compra no se completa

    Ejemplos:
      | caso                 | nombre     | tarjeta          |
      | nombre ni tarjeta    |            |                  |
      | nombre               |            | 4111111111111111 |
      | tarjeta de crédito   | Juan Perez |                  |

  # Los escenarios @defecto validan el comportamiento ESPERADO. Hoy fallan a propósito porque
  # demoblaze tiene el defecto. Se excluyen de la ejecución por defecto (ver readme.txt).
  @negativo @defecto
  Escenario: No se permite comprar con datos de tarjeta inválidos
    Cuando completa el formulario de compra con los datos
      | nombre     | pais     | ciudad   | tarjeta | mes | anio  |
      | Juan Perez | Colombia | Medellin | abc     | 99  | texto |
    Y intenta finalizar la compra
    Entonces la compra no se completa

  @defecto
  Escenario: El comprobante muestra la fecha del día de la compra
    Cuando completa el formulario de compra con los datos
      | nombre     | pais     | ciudad   | tarjeta          | mes | anio |
      | Juan Perez | Colombia | Medellin | 4111111111111111 | 12  | 2027 |
    Y finaliza la compra
    Entonces el comprobante muestra la fecha de hoy
