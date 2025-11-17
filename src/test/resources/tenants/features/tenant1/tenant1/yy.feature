Feature: yy Listing

  Scenario Outline: Retrieve and Set auth token for the the user
    Given User authenticate "<clientId>" with "<userName>" and "<password>" in account service.
    Examples:
      | userName               | clientId    | password                  |
      | automationAccountEmail | AppClientId | automationAccountPassword |

#  Scenario: Send a yy request
#    When User send a yy request using "837p.dat" file.
#    Then verify service status code is 200.
#    And verify that actual values from response are same as expected values as given below
#      | payloadType[1].type | X12_xxxx_Response_xxxx |
#
#  Scenario: Get yy List
#    When "automationAccountEmail" sends a GET request to yy endpoint with page 1 and size 5.
#    Then verify service status code is 200 and it has "success" in response.

  Scenario Outline: Process yy
    When xyz test is executed for scenario "<scenarioId>"
    Examples:
      | scenarioId |
      | S001       |