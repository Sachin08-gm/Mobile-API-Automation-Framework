
package com.accenture.automation.tests;

import com.accenture.automation.clients.AuthManager;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PatchProductTest extends BaseTest {

    @Test
    public void patchProduct() {

        String token = AuthManager.getToken();

        // Existing product ID
        int productId = 19;

        // Complete product details for PUT update
        String requestBody = """
                {
                    "sku": "AUTO-PUT-3001",
                    "name": "Updated Automation Keyboard",
                    "category": "jhdjhedjejd",
                    "price": 10000,
                    "stock": 8989,
                    "description": "''''''''''''''''''"
                }
                """;

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .pathParam("id", productId)
                .when()
                .put("/api/products/{id}");

        System.out.println("PUT Status: " + response.getStatusCode());
        response.prettyPrint();

        assertEquals(response.getStatusCode(), 200);

        // Verify updated product using GET
        Response getResponse = given()
                .pathParam("id", productId)
                .when()
                .get("/api/products/{id}");

        assertEquals(getResponse.getStatusCode(), 200);

        assertEquals(
                getResponse.jsonPath().getString("product.name"),
                "Updated Automation Keyboard"
        );

        System.out.println("Product updated and verified successfully!");
    }
}
