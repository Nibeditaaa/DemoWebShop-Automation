Feature: CRUD operations using reqres API

  Scenario: GET user by ID
    Given I set the base URI to "https://reqres.in/api"
    When I send a GET request to endpoint "/users/2"
    Then the response status code should be 200

  Scenario: POST a new user
    Given I set the base URI to "https://reqres.in/api"
    When I send a POST request to endpoint "/users" with body:
      """
      {
        "id": 7,
        "email": "nibedita.bluth@reqres.in",
        "first_name": "Nibedita",
        "last_name": "Sahoo"
      }
      """
    Then the response status code should be 201

  Scenario: PUT to update a user
    Given I set the base URI to "https://reqres.in/api"
    When I send a PUT request to endpoint "/users/7" with body:
      """
      {
        "email": "nibedita.updated@reqres.in",
        "first_name": "Nibedita",
        "last_name": "Sahu"
      }
      """
    Then the response status code should be 200

  Scenario: DELETE a user
    Given I set the base URI to "https://reqres.in/api"
    When I send a DELETE request to endpoint "/users/7"
    Then the response status code should be 204