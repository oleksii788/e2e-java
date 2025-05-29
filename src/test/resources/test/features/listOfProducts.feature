@regression
@add_product
Feature: List of Products

  Background:
    Given the base API URL is "/api/v1/products"

  Scenario: user can get the List of products
    When user send a GET request to "/list"
    Then the response status code should be 200
    And the response should be a valid product JSON array

  Scenario: user can get the List of products with full search criteria
    When user send a POST request to "/search" with body
      | name         | value  | path           |
      | manufacturer | string | $.manufacturer |
      | brandName    | string | $.brandName    |
    Then the response status code should be 200
    And the response should be a valid product JSON array

  Scenario: user can get empty list if no products match (manufacturer exists, brandName does not)
    When user send a POST request to "/search" with body
      | name         | value     | path           |
      | manufacturer | string    | $.manufacturer |
      | brandName    | notExists | $.brandName    |
    Then the response status code should be 200
    And the response should be empty JSON array

  Scenario: user can get empty list if no products match (brandName exists, manufacturer does not)
    When user send a POST request to "/search" with body
      | name         | value     | path           |
      | manufacturer | notExists | $.manufacturer |
      | brandName    | string    | $.brandName    |
    Then the response status code should be 200
    And the response should be empty JSON array