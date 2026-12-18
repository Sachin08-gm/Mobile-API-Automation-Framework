
package com.accenture.automation.tests;

import com.accenture.automation.clients.AuthManager;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class DataDrivenCreateProductTest extends BaseTest {

    private static final String BASE_URL =
            "https://qa-playground-automation-testing.onrender.com";

    @DataProvider(name = "productData")
    public Object[][] productData() {
        return new Object[][]{
                {"AUTO-101", "Wireless Mouse", "Electronics", 19.99, 100},
                {"AUTO-102", "Gaming Keyboard", "Electronics", 49.99, 50},
                {"AUTO-103", "USB Cable", "Accessories", 9.99, 200},
                {"AUTO-104", "Laptop Stand", "Accessories", 29.99, 75},
                {"AUTO-105", "Bluetooth Speaker", "Electronics", 39.99, 60},
                {"AUTO-106", "Web Camera", "Electronics", 59.99, 40},
                {"AUTO-107", "Headphones", "Electronics", 79.99, 80},
                {"AUTO-108", "Phone Charger", "Accessories", 14.99, 150},
                {"AUTO-109", "Monitor", "Electronics", 199.99, 25},
                {"AUTO-110", "Mouse Pad", "Accessories", 7.99, 120}
        };
    }

    @Test(dataProvider = "productData")
    public void createProduct(
            String sku,
            String name,
            String category,
            double price,
            int stock) {

        // Get authentication token
        String token = AuthManager.getToken();

        // Prepare request body
        String requestBody = """
                {
                    "sku": "%s",
                    "name": "%s",
                    "category": "%s",
                    "price": %.2f,
                    "stock": %d,
                    "description": "Created using REST Assured DataProvider"
                }
                """.formatted(sku, name, category, price, stock);

        // Send POST request
        Response response = given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .accept("application/json")
                .body(requestBody)
                .when()
                .post("/api/products");

        // Print test details
        System.out.println("\n====================================");
        System.out.println("Product Name : " + name);
        System.out.println("Product SKU  : " + sku);
        System.out.println("Status Code  : " + response.getStatusCode());
        System.out.println("Response     :");
        response.prettyPrint();
        System.out.println("====================================");

        // Validate response
        assertEquals(
                response.getStatusCode(),
                201,
                "Product creation failed for: " + name
        );

        // Validate response contains product ID
        Integer productId = response.jsonPath().getInt("product.id");

        assertNotNull(
                productId,
                "Product ID was not returned for: " + name
        );

        System.out.println("Created Product ID: " + productId);
    }
}
