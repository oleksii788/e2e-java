package test.restApi;


import io.restassured.response.Response;

import static com.google.common.net.HttpHeaders.CONTENT_TYPE;
import static io.restassured.RestAssured.given;
import static test.utils.Const.APPLICATION_JSON;

public class RestAssuredRequest {

    public static Response getResponse(final String baseUrl, final String path) {
        return given()
                .baseUri(baseUrl)
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .get(path)
                .then().extract().response();
    }

    public static Response postResponse(final String baseUrl, final String path, final String body) {
        return given()
                .baseUri(baseUrl)
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .body(body)
                .post(path)
                .then().extract().response();
    }
}
