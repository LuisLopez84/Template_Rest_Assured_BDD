@Regression
Feature: CRUD de productos en FakeStoreAPI
  Como tester
  Quiero realizar pruebas de API sobre productos
  Para validar las operaciones CRUD en https://fakestoreapi.com

  Scenario: Obtener todos los productos
    Given url "https://fakestoreapi.com/products"
    When ejecuto el método GET
    Then el código de estado debe ser 200
    And la respuesta debe coincidir con el esquema "schemas/allProductsSchema.json"

  Scenario: Crear un nuevo producto
    Given url "https://fakestoreapi.com/products"
    And el request body desde el archivo "data/productData.json"
    When ejecuto el método POST
    Then el código de estado debe ser 201
    And la respuesta debe coincidir con el esquema "schemas/singleProductSchema.json"

  Scenario: Obtener un producto existente
    Given url "https://fakestoreapi.com/products/1"
    When ejecuto el método GET
    Then el código de estado debe ser 200
    And la respuesta debe coincidir con el esquema "schemas/singleProductSchema.json"

  Scenario: Actualizar un producto existente
    Given url "https://fakestoreapi.com/products/1"
    And el request body desde el archivo "data/productData.json"
    When ejecuto el método PUT
    Then el código de estado debe ser 200
    And la respuesta debe coincidir con el esquema "schemas/singleProductSchema.json"

  Scenario: Eliminar un producto existente
    Given url "https://fakestoreapi.com/products/1"
    When ejecuto el método DELETE
    Then el código de estado debe ser 200