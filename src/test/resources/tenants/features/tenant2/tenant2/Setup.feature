Feature: Setup

  Scenario Outline: 01 Retrieve and Set auth token for the the user
    Given User authenticate "<clientId>" with "<userName>" and "<password>" in account service.
    Examples:
      | userName               | clientId    | password                  |
      | automationAccountEmail | AppClientId | automationAccountPassword |

  Scenario: 02 - Get list of available xx API macros
    When I send a GET request to "getMacros"
    Then the response status code should be 200
    And the response should contain a list of macros

  Scenario: 03 - Fetch xx API configuration
    When I have fetched xx api configuration

  Scenario: 04 - Validate Test Connection functionality
    When I enter Access Token URL, Client ID, and Client Secret from config
    Then I should see a success response confirming token validity

  Scenario: 05 - Validate Test xx API functionality
    When I enter xx API URL, MI from config where:
      | MI     |
      | 600001 |
    Then I should see a success response confirming token validity

  Scenario: 06 - Successfully save xx Database Setup configuration
    When I update the xx API configuration
    Then the configuration should be saved successfully