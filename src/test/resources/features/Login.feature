Feature: Login

  Scenario: Valid login
    Given User launches login page
    When User enters valid credentials
    Then User should login successfully