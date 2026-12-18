
package com.accenture.automation.tests;

import com.accenture.automation.clients.AuthManager;
import com.accenture.automation.endpoints.Endpoints;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class UpdateProductTest extends BaseTest {

    @Test
    public void updateProduct() {

        String token = AuthManager.getToken();

        int productId = 18;

        String requestBody = """
                {
                    "sku": "AUTO-1002",
                    "name": "Its a BOX",
                    "category": "yes i am box",
                    "price": 10,
                    "stock": 10,
                    "description": "Updated using Mr.Sachin GM"
                }
                """;

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .put(Endpoints.PRODUCT_BY_ID, productId);

        System.out.println("Update Status: "
                + response.getStatusCode());

        response.prettyPrint();

        assertEquals(response.getStatusCode(), 200);
    }
}
