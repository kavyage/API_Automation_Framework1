package apis;

import com.google.gson.JsonObject;
import core.ApiClient;
import io.restassured.response.Response;
import utils.ConfigManager;

public class xxApi extends ApiClient {

    public String getendpoint(String endpointKey) {
        return ConfigManager.getProperty(endpointKey);
    }

    public Response getAvailable(String endpointKey) {
        String resolvedPath = getendpoint(endpointKey);
        return getRequest(resolvedPath);
    }

    public Response testConnection(String endpointKey, JsonObject payload) {
        return postRequest(endpointKey, payload.toString());
    }

    public Response updatexx(String endpointKey, JsonObject payload) {
        return putRequest(endpointKey, payload.toString());
    }

    public JsonObject PayloadFromConfig(boolean connectScenario) {
        JsonObject payload = ConfigManager.getTestConnectionPayload();
        String currentTime = java.time.format.DateTimeFormatter
                .ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
                .withZone(java.time.ZoneOffset.UTC)
                .format(java.time.Instant.now());

        payload.addProperty("createdAt", currentTime);
        payload.addProperty("modifiedAt", currentTime);
        if (connectScenario) {
            payload.remove("xxApiUri");
            payload.remove("macroValues");
        }
        return payload;
    }


}