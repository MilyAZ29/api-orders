Feature: Gestion de pedidos

  Scenario: Crear pedido exitosamente

    Given el servicio de pedidos esta disponible

    When envio un nuevo pedido

    Then el pedido debe registrarse correctamente