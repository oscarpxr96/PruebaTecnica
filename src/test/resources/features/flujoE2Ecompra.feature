Feature: Flujo E2E de compra en saucedemo

  Scenario: Flujo E2E positivo de compra en saucedemo
    Given que el usuario ingresa a saucedemo
    When ingresa con el usuario "standard_user" y contraseña "secret_sauce"
    And realiza el proceso de compra, checkout y diligenciamiento de informacion de envio
    Then el sistema finalizara la compra y se visualizara el mensaje de confirmacion "Thank you for your order!"