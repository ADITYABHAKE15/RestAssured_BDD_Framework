Feature: User API Testing

  Scenario: Create a new user
    Given I create a user with name "Vishakha" and job "Tester"
    Then the response status code should be 201
    And the response should contain the name "Vishakha"
