Feature: Setup

  Scenario Outline: Retrieve and Set auth token for the the user
    Given User authenticate "<clientId>" with "<userName>" and "<password>" in account service.
    Examples:
      | userName               | clientId    | password                  |
      | automationAccountEmail | AppClientId | automationAccountPassword |

  Scenario: 01 - Get list of available xx API macros
    When I send a GET request to "getMacros"
    Then the response status code should be 200
    And the response should contain a list of macros

  Scenario: 02 - Validate Test Connection functionality
    When I enter Access Token URL, Client ID, and Client Secret from config
#    Then the Test Connection button should be enabled
#    When I click the Test Connection button
#    Then I should see a success response confirming token validity
#
#  Scenario: 03 - Test xx API should only be enabled when xx API URL is filled
#    Given I am on the xx Database Setup screen
#    When I leave the xx API URL field empty
#    Then the Test xx API button should be disabled
#    When I enter xx API URL from config
#    Then the Test xx API button should be enabled
#    When I click the Test xx API button
#    Then I should see a successful API response with expected structure
#
#  Scenario: 04 - Successfully save xx Database Setup configuration
#    Given I have filled all required fields from config
#    When I click the Save button
#    Then the configuration should be saved successfully
#    And a confirmation message should be displayed
#
#  Scenario: 05 - Cancel should discard form changes and return to Global Setup
#    Given I have entered values in the form
#    When I click the Cancel button
#    Then the form should be cleared or navigation returns to Global Setup page