Feature: API ReqRes - Obtener usuarios
  Como tester de APIs
  Quiero consultar los usuarios de ReqRes
  Para validar que el servicio responde correctamente

  Scenario: Obtener lista de usuarios
    Given la API está disponible
    When realizo una petición GET a "/api/users?page=2"
    Then la respuesta debe tener código de estado 200
    And el campo "data" debe contener usuarios


  Scenario: Crear usuario con datos JSON
    Given la API está disponible
    When realizo una petición POST a "/api/users" con el archivo "post.json"
    Then la respuesta debe tener código de estado 201