
package com.accenture.automation.clients;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiClient {

    private static final String BASE_URL =
            "https://qa-playground-automation-testing.onrender.com";

    public static RequestSpecification getRequestSpec() {

        return RestAssured.given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .log().all();
    }
}
