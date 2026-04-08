Feature: Compra de productos en la tienda

  Scenario Outline: Usuario selecciona productos y completa una compra exitosa
    Given el usuario navega el catálogo de productos

    When agrega el producto "<producto_1>" al carrito confirmando la operación
    And regresa al catálogo principal
    And agrega el producto "<producto_2>" al carrito confirmando la operación
    And accede al carrito de compras
    Then el carrito contiene 2 productos seleccionados
    
    When inicia el proceso de compra
    And completa el formulario con:
      | nombre  | <nombre>  |
      | pais    | <pais>    |
      | ciudad  | <ciudad>  |
      | tarjeta | <tarjeta> |
      | mes     | <mes>     |
      | anio    | <anio>    |
    And confirma la compra
    Then se muestra el mensaje de confirmación "<mensaje_confirmacion>"

  Examples:
    | producto_1 | producto_2 | nombre          | pais      | ciudad       | tarjeta          | mes | anio | mensaje_confirmacion          |
    | 1          | 2          | Dylan Peterson  | México    | Guadalajara  | 346396417717811  | 04  | 2027 | Thank you for your purchase! |
    | 3          | 4          | Matthew Brown   | Argentina | Buenos Aires | 3599809269800031 | 04  | 2029 | Thank you for your purchase! |
    | 5          | 6          | Hannah Gonzalez | Chile     | Santiago     | 342982378814692  | 04  | 2029 | Thank you for your purchase! |
    | 7          | 8          | Penelope Evans  | Perú      | Lima         | 349793781307329  | 04  | 2030 | Thank you for your purchase! |
    | 9          | 1          | Andrew Wilson   | Colombia  | Bogotá       | 3580905172569399 | 04  | 2027 | Thank you for your purchase! |