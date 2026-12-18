
package com.accenture.automation.tests;

import com.accenture.automation.clients.AuthManager;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class DataDrivenDeleteProductTest extends BaseTest {

    private static final String BASE_URL =
            "https://qa-playground-automation-testing.onrender.com";

    @DataProvider(name = "productIds")
    public Object[][] productIds() {
        return new Object[][]{
                {17},
                {18},
                {19},
                {20},
                {21},
                {22},
                {23},
                {24},
                {25},
                {26}
        };
    }

    @Test(dataProvider = "productIds")
    public void deleteProduct(int productId) {

        String token = AuthManager.getToken();

        Response response = given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .accept("application/json")
                .when()
                .delete("/api/products/" + productId);

        System.out.println("\n================================");
        System.out.println("Product ID: " + productId);
        System.out.println("Status Code: " + response.getStatusCode());
        response.prettyPrint();
        System.out.println("================================");

        assertEquals(
                response.getStatusCode(),
                200,
                "Delete failed for product ID: " + productId
        );
    }
}
