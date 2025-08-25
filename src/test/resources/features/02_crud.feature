@Regression
Feature: CRUD de usuarios en ReqRes API
  Como QA
  Quiero validar los métodos GET, POST, PUT, PATCH y DELETE
  Para asegurar que la API responde correctamente

  Scenario: Consultar lista de usuarios
    When consulto los usuarios
    Then la respuesta tiene status 200
    And la respuesta cumple con el esquema "data/getUsersSchema.json"

  Scenario: Crear un nuevo usuario
    When creo un usuario
    Then la respuesta tiene status 201
    And la respuesta cumple con el esquema "data/createUserSchema.json"

  Scenario: Actualizar usuario con PUT
    When actualizo un usuario con PUT
    Then la respuesta tiene status 200
    And la respuesta cumple con el esquema "data/updateUserSchema.json"

  Scenario: Actualizar usuario con PATCH
    When actualizo un usuario con PATCH
    Then la respuesta tiene status 200
    And la respuesta cumple con el esquema "data/updateUserSchema.json"

  Scenario: Eliminar un usuario
    When elimino un usuario
    Then la respuesta tiene status 204