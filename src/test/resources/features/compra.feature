# language: es
Feature: Flujo de compra en DemoBlaze
  Como usuario de DemoBlaze
  Quiero agregar productos al carrito y completar una compra
  Para validar el flujo E2E de compra de la tienda

  Background:
    Given el usuario se encuentra en la página principal de DemoBlaze

  Scenario: Compra exitosa con dos productos
    When el usuario agrega el producto "Samsung galaxy s6" al carrito
    And el usuario agrega el producto "Nokia lumia 1520" al carrito
    And el usuario navega al carrito de compras
    Then el carrito debe contener 2 productos
    When el usuario completa el formulario de compra con los datos:
      | nombre    | María Belén       |
      | pais      | Colombia           |
      | ciudad    | Bogotá             |
      | tarjeta   | 4111111111111111   |
      | mes       | 12                 |
      | anio      | 2025               |
    And el usuario confirma la compra
    Then la compra debe completarse exitosamente
