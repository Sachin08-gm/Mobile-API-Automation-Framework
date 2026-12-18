package com.accenture.automation.tests;

import com.accenture.automation.endpoints.Endpoints;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class NegativeUserTest extends BaseTest {

    @Test
    public void verifyInvalidUserAPI() {

        Response response = given()
                .when()
                .get(Endpoints.USER_BY_ID, 9999);

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        response.prettyPrint();

        assertEquals(response.getStatusCode(), 404);
    }
}