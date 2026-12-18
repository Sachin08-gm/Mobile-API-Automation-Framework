
package com.accenture.automation.tests;

import com.accenture.automation.clients.AuthManager;
import com.accenture.automation.endpoints.Endpoints;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class CreateProductTest extends BaseTest {

    @Test
    public void createProduct() {

        String token = AuthManager.getToken();

        String requestBody = """
                {
                    "sku": "AUTO-1002",
                    "name": "UUUUUUUUUUU",
                    "category": "DDDDDDDDDDD",
                    "price": 100.99,
                    "stock": 10000,
                    "description": "Created using ME"
                }
                """;

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post(Endpoints.PRODUCTS);

        System.out.println("Create Product Status: "
                + response.getStatusCode());

        response.prettyPrint();

        assertEquals(response.getStatusCode(), 201);

        assertNotNull(response.jsonPath().get("product"),
                "Created product should be returned");
    }
}
