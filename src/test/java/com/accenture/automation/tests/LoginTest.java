
package com.accenture.automation.tests;

import com.accenture.automation.endpoints.Endpoints;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private static final String EMAIL = "admin@qaplayground.test";
    private static final String PASSWORD = "Admin123!";

    @Test
    public void verifyAdminLogin() {

        Response response = given()
                .header("Content-Type", "application/json")
                .body("{\"email\":\"" + EMAIL +
                        "\",\"password\":\"" + PASSWORD + "\"}")
                .when()
                .post(Endpoints.LOGIN);

        System.out.println("Login Status Code: " +
                response.getStatusCode());

        response.prettyPrint();

        assertEquals(response.getStatusCode(), 200);

        String token = response.jsonPath().getString("token");

        assertNotNull(token, "Authentication token should not be null");
        assertTrue(!token.isEmpty(), "Authentication token should not be empty");

        System.out.println("Login successful. Bearer token received.");
    }
}
