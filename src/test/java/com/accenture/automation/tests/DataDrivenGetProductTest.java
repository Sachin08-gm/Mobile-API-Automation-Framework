
package com.accenture.automation.tests;

import com.accenture.automation.utils.ResponseValidator;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.testng.Assert.*;

public class DataDrivenGetProductTest extends BaseTest {

    private static final String BASE_URL =
            "https://qa-playground-automation-testing.onrender.com";

    @DataProvider(name = "productIds")
    public Object[][] productIds() {
        return new Object[][]{
                {1}, {2}, {3}, {4}, {5},
                {6}, {7}, {8}, {9}, {10}
        };
    }

    @Test(dataProvider = "productIds")
    public void getProductById(int productId) {

        Response response = given()
                .baseUri(BASE_URL)
                .accept("application/json")
                .when()
                .get("/api/products/" + productId);

        System.out.println("\nProduct ID: " + productId);
        response.prettyPrint();

        // Common validations
        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseTime(response, 10000);
        ResponseValidator.validateResponseBody(response);
        ResponseValidator.validateContentType(response);

        // JSON Schema validation
        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("product-schema.json"));

        // Product-specific validations
        int actualId = response.jsonPath().getInt("product.id");
        String productName = response.jsonPath().getString("product.name");
        double price = response.jsonPath().getDouble("product.price");

        assertEquals(actualId, productId);
        assertNotNull(productName);
        assertTrue(price > 0);

        System.out.println("Schema validation passed for: " + productName);
    }
}
