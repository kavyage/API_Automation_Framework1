package stepDefinitions;

import apis.yyApi;
import dto.ScenarioData;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.Serenity;
import org.junit.jupiter.api.Assertions;
import serenitysteps.CommonSteps;
import utils.ExcelUtils;

import java.util.HashMap;
import java.util.Map;

public class yyStepsDefinitions extends CommonSteps {

    @Steps
    private final yyApi yyApi = new yyApi();

    private ScenarioData scenarioData;

    @When("{string} sends a GET request to yy endpoint.")
    public void userSendsAGETRequestToyyEndpoint(String username) {
        response = yyApi.getyy();
        response.then().log().all();
    }

    @Then("verify service status code is {int} and it has {string} in response.")
    public void verifyServiceStatusCodeIsAndItHasInResponse(int statusCode, String responseType) {
        verifyStatusCode(statusCode, response);
        validateResponseIsSuccess(responseType, response);
    }

    @When("{string} sends a GET request to yy endpoint with page {int} and size {int}.")
    public void sendsAGETRequestToyyEndpointWithPageAndSize(String username, int listPage, int pageSize) {
        response = yyApi.getyy(listPage, pageSize);
        response.then().log().all();
    }

    @When("User send a yy request using {string} file.")
    public void userSendAyyRequestUsingFile(String testDataFileName) throws Exception {
        response = yyApi.sendyyRequest(testDataFileName);
        verifyStatusCode(200, response);
    }

    @And("verify that actual values from response are same as expected values as given below")
    public void verifyThatActualValuesFromResponseAreSameAsExpectedValuesAsGivenBelow(Map<String, Object> expectedValueMap) {
//        Map<String, Object> expectedValuesMap = new HashMap<>();
//        expectedValuesMap.putAll(expectedValueMap);
        Map<String, Object> expectedValuesMap = new HashMap<>(expectedValueMap);
        verifyActualResponseValuesAndExpectedValuesAreEqual(expectedValuesMap);
    }

    @Then("verify service status code is {int}.")
    public void verifyServiceStatusCodeIs(int statusCode) {
        verifyStatusCode(statusCode, response);
    }

    @When("xyz test is executed for scenario {string}")
    public void xyzTestIsExecutedForScenario(String scenarioId) throws Exception {
        scenarioData = ExcelUtils.getScenarioById("test_scenarios.xlsx", "Sheet1", scenarioId);
        Assertions.assertNotNull(scenarioData, "Scenario not found!");

        Serenity.setSessionVariable("scenarioData").to(scenarioData);

        response = yyApi.sendyyRequest(scenarioData);
        response.then().log().all();
    }
}
