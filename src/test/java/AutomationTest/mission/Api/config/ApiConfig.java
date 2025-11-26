package AutomationTest.mission.Api.config;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiConfig {

    // central place for the key in case it ever changes
    private static final String API_KEY = "reqres-free-v1";

    static {
        // Base URL for ReqRes
        RestAssured.baseURI = "https://reqres.in";

    }

    public static RequestSpecification givenBase() {
        return RestAssured
                .given()
                .log().all()                       // log request for debugging
                .header("Content-Type", "application/json")
                // ✅ This is exactly what the docs show:
                .header("x-api-key", API_KEY);
    }
}
