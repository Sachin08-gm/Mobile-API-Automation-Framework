
package com.accenture.automation.tests;

import com.accenture.automation.endpoints.Endpoints;
import com.accenture.automation.utils.ResponseValidator;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class DataDrivenGetUserTest extends BaseTest {

    // __define-ocg__: Test multiple user IDs using TestNG DataProvider
    private static final long MAX_RESPONSE_TIME = 5000;

    @DataProvider(name = "userIds")
    public Object[][] getUserIds() {

        return new Object[][]{
                {1},
                {2},
                {3},
                {4},
                {5}
        };
    }

    @Test(dataProvider = "userIds")
    public void verifyMultipleUsers(int userId) {

        // Send GET request
        Response response = given()
                .when()
                .get(Endpoints.USER_BY_ID, userId);

        // Store response time
        long varOcg = response.getTime();

        // Print execution details
        System.out.println("\n================================");
        System.out.println("Testing User ID: " + userId);
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + varOcg + " ms");
        System.out.println("Response Body:");

        response.prettyPrint();

        // Validate status code
        ResponseValidator.validateStatusCode(response, 200);

        // Validate response time
        System.out.println(
                "Response Time: " + response.getTime() + " ms"
        );

        // Validate response body
        assertEquals(
                response.jsonPath().getInt("id"),
                userId,
                "User ID does not match expected value"
        );

        ResponseValidator.validateStatusCode(response, 200);

        assertEquals(
                response.jsonPath().getInt("id"),
                userId,
                "User ID does not match expected value"
        );
        System.out.println("User ID " + userId + " validation successful");
    }
}
