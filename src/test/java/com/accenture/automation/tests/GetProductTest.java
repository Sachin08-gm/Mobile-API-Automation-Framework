
package com.accenture.automation.tests;

import com.accenture.automation.endpoints.Endpoints;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class GetProductTest extends BaseTest {

    @Test
    public void verifyCreatedProduct() {

        // Existing product ID
        int productId = 19;

        // GET product by ID
        Response response = given()
                .header("Accept", "application/json")
                .pathParam("id", productId)
                .when()
                .get(Endpoints.PRODUCT_BY_ID);

        // Print response
        System.out.println("GET Product Status: " + response.getStatusCode());
        response.prettyPrint();

        // Validate status code
        assertEquals(response.getStatusCode(), 200);

        // Validate response fields
        assertNotNull(response.jsonPath().get("product"));

        assertEquals(response.getStatusCode(), 200);

        assertNotNull(response.jsonPath().get("product.id"));
        assertNotNull(response.jsonPath().getString("product.name"));
        assertNotNull(response.jsonPath().getString("product.category"));
        assertNotNull(response.jsonPath().get("product.price"));
        assertNotNull(response.jsonPath().get("product.stock"));

        System.out.println("Product retrieved and verified successfully!");
    }
}
