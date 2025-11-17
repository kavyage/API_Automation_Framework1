package core;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;
import utils.ConfigManager;

public abstract class BaseApi {
    protected RequestSpecification requestSpec;

    public BaseApi() {
        RestAssured.baseURI = ConfigManager.getProperty("ServiceBaseUrl");
        requestSpec = SerenityRest.given()
                .header("Authorization", "Bearer " + AuthManager.getToken())
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .log().all();
    }
}
