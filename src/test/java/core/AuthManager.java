package core;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;
import utils.ConfigManager;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static core.ApplicationConstant.GRANT_TYPE;

public class AuthManager {

    private static final Map<String, String> tokenCache = new ConcurrentHashMap<>();
    private static String accessToken;
    private static Instant tokenExpiry;
    private static String username;

    public static void fetchTokenOncePerFeature(String clientId, String usernameProperty, String password) {
        username = usernameProperty;
        if (!tokenCache.containsKey(username)) {
            tokenCache.put(username, fetchNewToken(clientId, username, password));
        }
    }

    public static String getToken() {
        return tokenCache.get(username);
    }

//    public static String getToken() {
//        if (accessToken == null || Instant.now().isAfter(tokenExpiry)) {
//            fetchNewToken();
//        }
//        return accessToken;
//    }

    private static String fetchNewToken(String clientId, String username, String password) {
        RequestSpecification requestSpecification = SerenityRest.given()
                .contentType(ContentType.URLENC.withCharset("UTF-8"))
                .formParam("grant_type", GRANT_TYPE)
                .formParam("client_id", ConfigManager.getProperty(clientId))
                .formParam("username", ConfigManager.getProperty(username))
                .formParam("password", ConfigManager.getProperty(password))
                .log().all();
        Response response = requestSpecification.post(ConfigManager.getProperty("accountServiceBaseUrl") + ConfigManager.getProperty("accountServiceTokenEP"));
        response.then().log().all();

        return response.jsonPath().getString("access_token");
//        accessToken = response.jsonPath().getString("access_token");
//        int expiresIn = response.jsonPath().getInt("expires_in"); // Expiry time in seconds
//        tokenExpiry = Instant.now().plusSeconds(expiresIn - 60); // Buffer time to refresh early
//        return accessToken;
    }
}
