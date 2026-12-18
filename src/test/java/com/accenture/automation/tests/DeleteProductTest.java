
package com.accenture.automation.tests;

import com.accenture.automation.clients.AuthManager;
import com.accenture.automation.endpoints.Endpoints;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class DeleteProductTest extends BaseTest {

    @Test
    public void deleteProduct() {

        String token = AuthManager.getToken();

        int productId = 19;

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .when()
                .delete(Endpoints.PRODUCT_BY_ID, productId);

        System.out.println("Delete Status: "
                + response.getStatusCode());

        response.prettyPrint();

        assertEquals(response.getStatusCode(), 200);
    }
}
