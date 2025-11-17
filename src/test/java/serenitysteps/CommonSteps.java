package serenitysteps;

import core.AuthManager;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import org.assertj.core.api.SoftAssertions;
import org.junit.Assert;
import utils.ConfigManager;
import utils.Hooks;

import java.util.Map;

public class CommonSteps {
    public static Response response;
    private final SoftAssertions softAssertions = Hooks.getSoftAssertions();

    public static Response getLatestResponse() {
        return Serenity.sessionVariableCalled("response");
    }

    public static Response getFetchLatestResponse() {
        return Serenity.sessionVariableCalled("fetchResponse");
    }

    @Step("Get {0} auth token")
    public static void getUserAuthToken(String clientId, String username, String password) {
        AuthManager.fetchTokenOncePerFeature(clientId, username, password);
    }

    @Step("Verify status code is {0}")
    public void verifyStatusCode(int statusCode) {
        response = getLatestResponse();
        if (response == null) throw new IllegalStateException("No response set in Serenity session!");
        if ("true".equalsIgnoreCase(ConfigManager.getProperty("enableLogging"))) {
            response.then().log().all();
        }
        System.out.println(response.then().statusCode(statusCode));
    }

    @Step("Verify status code is {0}")
    public void verifyStatusCode(int statusCode, Response response) {
        if (ConfigManager.getProperty("enableLogging").equalsIgnoreCase("true"))
            response.then().log().all();
        response.then().statusCode(statusCode);
    }

    @Step("Verify if the response is {0}")
    public void validateResponseIsSuccess(String responseType) {
        Assert.assertTrue(response.asString().contains(responseType));
    }

    @Step("Verify if the response is {0}")
    public void validateResponseIsSuccess(String responseType, Response response) {
        Assert.assertTrue(response.asString().contains(responseType));
    }

    @Step
    public void verifyActualResponseValuesAndExpectedValuesAreEqual(Map<String, Object> mapExpectedValues) {
        for (Map.Entry<String, Object> field : mapExpectedValues.entrySet()) {
            if (field.getKey().contains("effectiveOn") || field.getKey().contains("expiresOn")) {
                softAssertions.assertThat(response.body().jsonPath().getString(field.getKey()).substring(0, 10))
                        .isEqualTo(field.getValue().toString());
            } else {
                softAssertions.assertThat(response.body().jsonPath().getString(field.getKey()))
                        .isEqualTo(field.getValue().toString());
            }
        }
    }

//    @Step
//    public RequestSpecification makeRequestHeader(String clientId, UserDto userDto, String baseUri) {
//        return SerenityRest.given().baseUri(CONFIG_PROPERTIES.getProperty(baseUri))
//                .contentType(ContentType.URLENC.withCharset("UTF-8")).formParam("grant_type", GRANT_TYPE)
//                .formParam("client_id", CONFIG_PROPERTIES.getProperty(clientId))
//                .formParam("username", CONFIG_PROPERTIES.getProperty(userDto.getUsername()))
//                .formParam("password", StringEncrypt.decrypt(CONFIG_PROPERTIES.getProperty(userDto.getPassword())));
//    }
}
