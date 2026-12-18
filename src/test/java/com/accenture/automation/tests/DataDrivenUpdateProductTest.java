
package com.accenture.automation.tests;

import com.accenture.automation.clients.AuthManager;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class DataDrivenUpdateProductTest extends BaseTest {

    private static final String BASE_URL =
            "https://qa-playground-automation-testing.onrender.com";

    @DataProvider(name = "productUpdateData")
    public Object[][] productUpdateData() {

        return new Object[][]{
                {1, "Updated Wireless Mouse", "Electronics", 24.99, 110},
                {2, "Updated Gaming Keyboard", "Electronics", 59.99, 55},
                {3, "Updated USB Cable", "Accessories", 12.99, 210},
                {4, "Updated Laptop Stand", "Accessories", 34.99, 80},
                {5, "Updated Bluetooth Speaker", "Electronics", 44.99, 65},
                {6, "Updated Web Camera", "Electronics", 64.99, 45},
                {7, "Updated Headphones", "Electronics", 89.99, 85},
                {8, "Updated Phone Charger", "Accessories", 16.99, 155},
                {9, "Updated Monitor", "Electronics", 219.99, 30},
                {10, "Updated Mouse Pad", "Accessories", 9.99, 125}
        };
    }

    @Test(dataProvider = "productUpdateData")
    public void updateProduct(
            int productId,
            String name,
            String category,
            double price,
            int stock) {

        String token = AuthManager.getToken();

        String requestBody = """
                {
                    "name": "%s",
                    "category": "%s",
                    "price": %.2f,
                    "stock": %d,
                    "description": "Updated using REST Assured DataProvider"
                }
                """.formatted(name, category, price, stock);

        Response response = given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .accept("application/json")
                .body(requestBody)
                .when()
                .put("/api/products/" + productId);

        System.out.println("\n================================");
        System.out.println("Product ID : " + productId);
        System.out.println("Product    : " + name);
        System.out.println("Status     : " + response.getStatusCode());
        response.prettyPrint();
        System.out.println("================================");

        assertEquals(
                response.getStatusCode(),
                200,
                "Product update failed for ID: " + productId
        );
    }
}
