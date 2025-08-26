@Regression
Feature: CRUD de productos en FakeStoreAPI
  Como tester
  Quiero realizar pruebas de API sobre productos
  Para validar las operaciones CRUD en https://fakestoreapi.com

  Scenario: Obtener todos los productos
    Given url "https://fakestoreapi.com/products"
    When method GET
    Then status 200
    And the response should match schema "schemas/allProductsSchema.json"

  Scenario: Crear un nuevo producto
    Given url "https://fakestoreapi.com/products"
    And request body from file "data/productData.json"
    When method POST
    Then status 200
    And the response should match schema "schemas/singleProductSchema.json"

  Scenario: Obtener un producto existente
    Given url "https://fakestoreapi.com/products/1"
    When method GET
    Then status 200
    And the response should match schema "schemas/singleProductSchema.json"

  Scenario: Actualizar un producto existente
    Given url "https://fakestoreapi.com/products/1"
    And request body from file "data/productData.json"
    When method PUT
    Then status 200
    And the response should match schema "schemas/singleProductSchema.json"

  Scenario: Eliminar un producto existente
    Given url "https://fakestoreapi.com/products/1"
    When method DELETE
    Then status 200