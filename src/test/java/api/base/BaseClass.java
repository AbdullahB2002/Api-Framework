package api.base;

import api.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BaseClass {
    private static String token;

    public BaseClass() {
//         base URI from config Properties
        RestAssured.baseURI = ConfigReader.get("baseUrl");
    }

//   Token Generation
    protected String getToken() {
        if (ConfigReader.get("baseUrl").contains("httpbin.org")) {
            return null; // no token needed
        }
        if (token == null) {
            token = loginAndGetToken();
        }
        return token;
    }
//login with token
    private String loginAndGetToken() {
        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body("{\"username\":\"" + ConfigReader.get("username") +
                        "\",\"password\":\"" + ConfigReader.get("password") + "\"}")
                .post("/login")
                .then()
                .statusCode(200)
                .extract()
                .response();

        return response.jsonPath().getString("token");
    }

   
    protected Response get(String endpoint) {
        return RestAssured
                .given()
                .when()
                .get(endpoint)
                .then()
                .extract().response();
    }

    
    protected Response post(String endpoint, String body) {
        return RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body)
                .post(endpoint)
                .then()
                .extract().response();
    }

    
    protected Response put(String endpoint, String body) {
        return RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body)
                .put(endpoint)
                .then()
                .extract().response();
    }

   
    protected Response delete(String endpoint) {
        return RestAssured
                .given()
                .delete(endpoint)
                .then()
                .extract().response();
    }
}
