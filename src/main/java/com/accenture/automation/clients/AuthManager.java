
package com.accenture.automation.clients;

import com.accenture.automation.endpoints.Endpoints;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthManager {

    private static String token;

    private AuthManager() {
    }

    public static String getToken() {

        if (token == null || token.isEmpty()) {

            String email = "admin@qaplayground.test";
            String password = "Admin123!";

            Response response = given()
                    .baseUri("https://qa-playground-automation-testing.onrender.com")
                    .header("Content-Type", "application/json")
                    .body("{\"email\":\"" + email +
                            "\",\"password\":\"" + password + "\"}")
                    .when()
                    .post(Endpoints.LOGIN);

            response.then().statusCode(200);

            token = response.jsonPath().getString("token");

            if (token == null || token.isEmpty()) {
                throw new RuntimeException(
                        "Authentication token was not returned"
                );
            }
        }

        return token;
    }
}
