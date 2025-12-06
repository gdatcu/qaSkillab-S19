Feature: Login Functionality on hapifyMe

  Scenario: Login with valid user
    Given I define the base URL as "https://test.hapifyme.com/api"
    And I prepare a login request for user "test_qa" with password "qazXSW@13"
    When I send a POST request to "/user/login.php"
    Then I receive a 200 status code
    And I receive a successful login message
