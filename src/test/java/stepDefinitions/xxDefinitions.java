package stepDefinitions;

import apis.xxApi;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.core.Serenity;
import serenitysteps.CommonSteps;
import utils.ConfigManager;
import utils.Hooks;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class xxDefinitions {

    xxApi xxApi = new xxApi();

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpointKey) {
        Response response = xxApi.getAvailable(endpointKey);
        response.then().log().all();
        Serenity.setSessionVariable("response").to(response);
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        CommonSteps commonSteps = new CommonSteps();
        commonSteps.verifyStatusCode(expectedStatusCode);
    }

    @And("the response should contain a list of macros")
    public void theResponseShouldContainAListOfMacros() {
        Response response = CommonSteps.getLatestResponse();
        List<String> expectedMacros = new ArrayList<>();
        ConfigManager.getExpectedMacrosArray().forEach(jsonElement -> expectedMacros.add(jsonElement.getAsString()));

        List<String> actualMacros = response.jsonPath().getList("value");
        System.out.println("Actual Macros: " + actualMacros);
        Hooks.getSoftAssertions()
                .assertThat(actualMacros)
                .containsExactlyInAnyOrderElementsOf(expectedMacros);
    }

    @When("I enter Access Token URL, Client ID, and Client Secret from config")
    public void iEnterAccessTokenURLClientIDAndClientSecretFromConfig() {
        Response latestresponse = CommonSteps.getFetchLatestResponse();
        JsonObject payload = xxApi.PayloadFromConfig(true);
        payload.addProperty("id", latestresponse.jsonPath().getString("value.id"));
        payload.addProperty("version", latestresponse.jsonPath().getString("value.version"));
        String endpoint = xxApi.getendpoint("xxTestConnection");
        Response response = xxApi.testConnection(endpoint, payload);
        Serenity.setSessionVariable("response").to(response);
    }

    @Then("I should see a success response confirming token validity")
    public void iShouldSeeASuccessResponseConfirmingTokenValidity() {
        Response response = CommonSteps.getLatestResponse();
        JsonObject exp = ConfigManager.getTestConnectionExpected();
        Map<String, Object> actual = response.jsonPath().getMap("");
        Map<String, Object> expected = new Gson().fromJson(exp.toString(), new TypeToken<Map<String, Object>>() {
        }.getType());
        System.out.println("Expected: " + expected);

        for (Map.Entry<String, Object> entry : expected.entrySet()) {
            Object actualValue = actual.get(entry.getKey());
            Hooks.getSoftAssertions()
                    .assertThat(actualValue).as("Mismatch: " + entry.getKey())
                    .isEqualTo(entry.getValue());
        }
    }

    @When("I enter xx API URL, MI from config where:")
    public void iEnterxxAPIURLMIFromConfigWhere(DataTable dataTable) {
        JsonObject payload = xxApi.PayloadFromConfig(false);
        JsonObject macrosValues = payload.getAsJsonObject("macroValues");
        Response latestresponse = CommonSteps.getFetchLatestResponse();
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : data) {
            for (Map.Entry<String, String> entry : row.entrySet()) {
                String col = entry.getKey();
                String value = entry.getValue();
                String macroKey = "##" + col + "##";
                if (macrosValues.has(macroKey)) {
                    macrosValues.addProperty(macroKey, value);
                }
            }
        }
        payload.addProperty("id", latestresponse.jsonPath().getString("value.id"));
        payload.addProperty("version", latestresponse.jsonPath().getString("value.version"));
        String endpoint = xxApi.getendpoint("xxTestAPI");
        Response response = xxApi.testConnection(endpoint, payload);
        Serenity.setSessionVariable("response").to(response);
    }

    @Then("the configuration should be saved successfully")
    public void theConfigurationShouldBeSavedSuccessfully() {
        Response response = CommonSteps.getLatestResponse();
        Response latestresponse = CommonSteps.getFetchLatestResponse();
        String id = latestresponse.jsonPath().getString("value.id");
        String version = latestresponse.jsonPath().getString("value.version");
        JsonObject exp = ConfigManager.getExpectedConfiguration();
        JsonObject expRoot = ConfigManager.getExpectedConfiguration();
        expRoot.remove("value");
        Map<String, Object> actualRoot = response.jsonPath().getMap("");
        Map<String, Object> expectedRoot = new Gson().fromJson(expRoot.toString(), new TypeToken<Map<String, Object>>() {
        }.getType());
        System.out.println("Expected Root: " + expectedRoot);

        for (Map.Entry<String, Object> entry : expectedRoot.entrySet()) {
            Object actualValue = actualRoot.get(entry.getKey());
            Hooks.getSoftAssertions()
                    .assertThat(actualValue).as("Root Mismatch: " + entry.getKey())
                    .isEqualTo(entry.getValue());
        }

        Map<String, Object> actualInner = (Map<String, Object>) actualRoot.get("value");
        Map<String, Object> expectxyznner = new Gson().fromJson(exp.get("value").toString(), new TypeToken<Map<String, Object>>() {
        }.getType());
        expectxyznner.put("id", id);
        expectxyznner.put("version", Integer.parseInt(version) + 1);
        System.out.println("Expected Inner: " + expectxyznner);
        for (Map.Entry<String, Object> entry : expectxyznner.entrySet()) {
            Object actualValue = actualInner.get(entry.getKey());
            Hooks.getSoftAssertions()
                    .assertThat(actualValue).as("Value Mismatch: " + entry.getKey())
                    .isEqualTo(entry.getValue());
        }


    }

    @When("I update the xx API configuration")
    public void iUpdateThexxAPIConfiguration() {
        Response latestresponse = CommonSteps.getFetchLatestResponse();
        JsonObject payload = xxApi.PayloadFromConfig(false);
        payload.remove("macroValues");
        payload.addProperty("id", latestresponse.jsonPath().getString("value.id"));
        payload.addProperty("version", latestresponse.jsonPath().getString("value.version"));
        String endpoint = xxApi.getendpoint("updatexxApi").replace("{id}", latestresponse.jsonPath().getString("value.id"));
        Response response = xxApi.updatexx(endpoint, payload);
        Serenity.setSessionVariable("response").to(response);

    }

    @When("I have fetched xx api configuration")
    public void iHaveFetchedxxApiConfiguration() {
        Response response = xxApi.getAvailable("fetchxxApi");
        response.then().log().all();
        Serenity.setSessionVariable("fetchResponse").to(response);
    }
}
