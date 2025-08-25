@Regression
Feature: API Testing CRUD en ReqRes

  Scenario: Obtener lista de usuarios
    Given la API de ReqRes está disponible
    When consulto la lista de usuarios en la página 2
    Then la respuesta debe contener usuarios

  Scenario: Crear un nuevo usuario
    Given la API de ReqRes está disponible
    When creo un usuario con nombre "Luis" y trabajo "QA Engineer"
    Then el usuario debe ser creado exitosamente

  Scenario: Actualizar usuario con PUT
    Given la API de ReqRes está disponible
    When actualizo el usuario con id "2" con nombre "Luis" y trabajo "Senior QA"
    Then la respuesta debe reflejar el cambio con PUT

  Scenario: Actualizar usuario con PATCH
    Given la API de ReqRes está disponible
    When modifico parcialmente el usuario con id "2" con nombre "Luis" y trabajo "Lead QA"
    Then la respuesta debe reflejar el cambio con PATCH

  Scenario: Eliminar usuario
    Given la API de ReqRes está disponible
    When elimino el usuario con id "2"
    Then la respuesta debe ser exitosa con status 204