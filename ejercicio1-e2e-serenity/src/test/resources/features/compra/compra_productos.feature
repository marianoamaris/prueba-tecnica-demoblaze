# language: es
@compra
Característica: Compra de productos en Demoblaze
  Como cliente de la tienda online Demoblaze
  Quiero agregar productos al carrito y pagarlos
  Para completar una compra de principio a fin

  @e2e @camino-feliz
  Escenario: Compra exitosa de dos productos
    Dado que el cliente abre la tienda Demoblaze
    Cuando agrega los siguientes productos al carrito
      | Samsung galaxy s6 |
      | Nokia lumia 1520  |
    Y visualiza el carrito
    Entonces el carrito contiene los productos agregados con su precio
    Y el total del carrito es la suma de los precios
    Cuando completa el formulario de compra con los datos
      | nombre     | pais     | ciudad   | tarjeta          | mes | anio |
      | Juan Perez | Colombia | Medellin | 4111111111111111 | 12  | 2027 |
    Y finaliza la compra
    Entonces ve el mensaje de confirmación "Thank you for your purchase!"
    Y el comprobante muestra el monto total, la tarjeta y el nombre ingresados
