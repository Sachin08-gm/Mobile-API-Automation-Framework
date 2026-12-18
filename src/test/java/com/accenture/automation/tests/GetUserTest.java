
package com.accenture.automation.tests;

import com.accenture.automation.clients.ApiClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import com.accenture.automation.endpoints.Endpoints;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static io.restassured.RestAssured.given;

public class GetUserTest extends BaseTest {
    @Test
    public void verifyGetUserAPI() {

        Response response = RestAssured
                .when()
                .get(Endpoints.USER_BY_ID, 1);


        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: ");
        response.prettyPrint();

        // Validate status code
        assertEquals(response.getStatusCode(), 200);

        // Validate response data
        assertEquals(response.jsonPath().getInt("id"), 1);

        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("user-schema.json"));

        assertEquals(
                response.jsonPath().getString("name"),
                "Leanne Graham"
        );

        assertNotNull(response.jsonPath().getString("email"));
    }
}
