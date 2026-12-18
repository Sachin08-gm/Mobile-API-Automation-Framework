
package com.accenture.automation.tests;

import com.accenture.automation.utils.ResponseValidator;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetAllProductsTest extends BaseTest {

    private static final String BASE_URL =
            "https://qa-playground-automation-testing.onrender.com";

    @Test
    public void getAllProducts() {

        // Send GET request
        Response response = given()
                .baseUri(BASE_URL)
                .accept("application/json")
                .when()
                .get("/api/products");

        // Print response
        System.out.println("Status Code: " + response.getStatusCode());
        response.prettyPrint();

        // Reusable response validations
        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseTime(response, 10000);
        ResponseValidator.validateResponseBody(response);
        ResponseValidator.validateContentType(response);
        ResponseValidator.validateJsonField(response, "products");
    }
}
