@regression
@add_product
Feature: Add product

  Background:
    Given the base API URL is "/api/v1/products"


  Scenario: user can add new product
    When user send a POST request to "/create" with body
      | name           | value        | path             |
      | manufacturer   | randomString | $.manufacturer   |
      | brandName      | randomString | $.brandName      |
      | substanceName  | randomString | $.substanceName  |
      | productNumbers | randomString | $.productNumbers |
    Then the response status code should be 200
    And the response should be a valid create product JSON object

  @bug
  @skip
  #expected to fail due to missing required field
  Scenario: user can't add new product with missing required fields (manufacturer missing)
    When user send a POST request to "/create" with body
      | name           | value        | path             |
      | brandName      | randomString | $.brandName      |
      | substanceName  | randomString | $.substanceName  |
      | productNumbers | randomString | $.productNumbers |
    Then the response status code should be 400
    And the response should be a invalid create product JSON object and error message "manufacturer is required"

  @bug
  @skip
  #expected to fail due to missing required field
  Scenario: user can't add new product with missing required fields (substanceName  missing)
    When user send a POST request to "/create" with body
      | name          | value        | path            |
      | brandName     | randomString | $.brandName     |
      | substanceName | randomString | $.substanceName |
    Then the response status code should be 400
    And the response should be a invalid create product JSON object and error message "substanceName is required"

  Scenario: user can't add new product with too long manufacturer name (max 50 symb)
    When user send a POST request to "/create" with body
      | name          | value          | path            |
      | manufacturer  | randomString51 | $.manufacturer  |
      | substanceName | randomString   | $.substanceName |
    Then the response status code should be 400
    And the response should be a invalid create product JSON object and error message "Error occurred while validating the Product, errors count: 1, violations found: ['manufacturer' -> length must be between 0 and 50]"

  @bug
  @skip
  #expected to fail due to substanceName name too long
  Scenario: user can't add new product with too long substance name (max 50 symb)
    When user send a POST request to "/create" with body
      | name          | value          | path            |
      | manufacturer  | randomString   | $.manufacturer  |
      | substanceName | randomString51 | $.substanceName |
    Then the response status code should be 400
    And the response should be a invalid create product JSON object and error message "Error occurred while validating the Product, errors count: 1, violations found: ['substanceName' -> length must be between 0 and 50]"

  @bug
  @skip
  #expected to fail due to brandName too long
  Scenario: user can't add new product with too long brand name (max 50 symb)
    When user send a POST request to "/create" with body
      | name          | value          | path            |
      | manufacturer  | randomString   | $.manufacturer  |
      | substanceName | randomString   | $.substanceName |
      | brandName     | randomString51 | $.brandName     |
    Then the response status code should be 400
    And the response should be a invalid create product JSON object and error message "Error occurred while validating the Product, errors count: 1, violations found: ['brandName ' -> length must be between 0 and 50]"

  @bug
  @skip
  #expected to fail due to productNumbers too long
  Scenario: user can't add new product with too long productNumbers (max 1000 symb)
    When user send a POST request to "/create" with body
      | name           | value           | path             |
      | manufacturer   | randomString    | $.manufacturer   |
      | substanceName  | randomString    | $.substanceName  |
      | productNumbers | randomString999 | $.productNumbers |
    Then the response status code should be 400
    And the response should be a invalid create product JSON object and error message "Error occurred while validating the Product, errors count: 1, violations found: ['productNumbers ' -> length must be between 0 and 999]"
