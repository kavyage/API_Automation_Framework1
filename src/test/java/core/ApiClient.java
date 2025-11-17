package core;

import io.restassured.response.Response;

public abstract class ApiClient extends BaseApi {

    protected Response getRequest(String endpoint) {
        Response response = requestSpec.get(endpoint);
        response.then().log().all();
        return response;
    }

    protected Response getRequest(String endpoint, int listPage, int pageSize) {
        Response response = requestSpec
                .queryParam("page", listPage)
                .queryParam("size", pageSize)
                .get(endpoint);
        response.then().log().all();
        return response;
    }

    protected Response postRequest(String endpoint, Object body) {
        Response response = requestSpec
                .body(body)
                .post(endpoint);
        response.then().log().all();
        return response;
    }

    protected Response putRequest(String endpoint, Object body) {
        Response response = requestSpec
                .body(body)
                .put(endpoint);
        response.then().log().all();
        return response;
    }
}
