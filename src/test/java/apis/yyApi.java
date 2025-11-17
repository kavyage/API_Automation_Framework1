package apis;

import core.ApiClient;
import dto.ScenarioData;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.ConfigManager;
import utils.JsonUtils;
import utils.xyzDataProcessor;

import static net.serenitybdd.rest.RestRequests.given;

public class yyApi extends ApiClient {

    private static final String yy_ENDPOINT = ConfigManager.getProperty("yy");
    private static final String REQUEST_TEMPLATE_PATH = "src/test/resources/tenants/testdata/core-yy-request.json";
    private static final String yy_DATA_PATH = "src/test/resources/tenants/testdata/" + ConfigManager.getProperty("tenant") + "/yy/";
    private static final String p_xyz_TEMPLATE_DATA_PATH = "src/test/resources/tenants/testdata/" + ConfigManager.getProperty("tenant") + "/yy/837p_template.dat";
    private static final String TEMP_xyz_DATA_PATH = "src/test/resources/tenants/testdata/" + ConfigManager.getProperty("tenant") + "/yy/temp_data/";

//    static {
//        // Ensure the temp directory exists
//        File tempDir = new File(TEMP_xyz_DATA_PATH);
//        if (!tempDir.exists()) {
//            tempDir.mkdirs();
//        }
//    }

    public Response getyyById(String yyID) {
        return getRequest(yy_ENDPOINT + "/" + yyID);
    }

    public Response getyy() {
        return getRequest(yy_ENDPOINT);
    }

    public Response getyy(int listPage, int pageSize) {
        return getRequest(yy_ENDPOINT, listPage, pageSize);
    }

    public Response sendyyRequest(String dataFileName) throws Exception {
        String requestBody = JsonUtils.prepareRequestWithBase64Data(REQUEST_TEMPLATE_PATH, yy_DATA_PATH, dataFileName);
        RequestSpecification requestSpecification = given()
                .baseUri(ConfigManager.getProperty("CoreServiceBaseUrl"))
                .header("Content-Type", "application/json")
                .header("SSL_CLIENT_S_DN", "CN=client, OU=UnifiedCompliance, O=xyz, L=WA, ST=WA, C=US")
                .body(requestBody)
                .log().all();
        Response response = requestSpecification
                .post(ConfigManager.getProperty("coreRequestEndpoint"));
        response.then().log().all();
        return response;
    }

    public Response sendyyRequest(ScenarioData scenarioData) throws Exception {
        String updatedxyzFilePath = xyzDataProcessor.updatexyzWithScenarioData(p_xyz_TEMPLATE_DATA_PATH, TEMP_xyz_DATA_PATH, scenarioData);
        String requestBody = JsonUtils.prepareRequestWithBase64Data(REQUEST_TEMPLATE_PATH, updatedxyzFilePath);
        RequestSpecification requestSpecification = given()
                .baseUri(ConfigManager.getProperty("CoreServiceBaseUrl"))
                .header("Content-Type", "application/json")
                .header("SSL_CLIENT_S_DN", "CN=client, OU=UnifiedCompliance, O=xyz, L=WA, ST=WA, C=US")
                .body(requestBody)
                .log().all();
        Response response = requestSpecification
                .post(ConfigManager.getProperty("coreRequestEndpoint"));
        response.then().log().all();
        return response;
    }
}
