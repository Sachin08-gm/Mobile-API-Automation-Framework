
package com.accenture.automation.tests;

import com.accenture.automation.clients.ApiClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class UpdateUserTest {

    @Test
    public void verifyUpdateUserAPI() {

        String requestBody = """
                {
                    "id": 1,
                    "name": "Sachin Updated",
                    "username": "sachin_updated",
                    "email": "sachin.updated@example.com"
                }
                """;

        Response response = ApiClient.getRequestSpec()
                .body(requestBody)
                .when()
                .put("/users/1");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        response.prettyPrint();

        // Validate status code
        assertEquals(response.getStatusCode(), 200);

        // Validate updated user details
        assertEquals(
                response.jsonPath().getString("name"),
                "Sachin Updated"
        );

        assertEquals(
                response.jsonPath().getString("username"),
                "sachin_updated"
        );

        assertEquals(response.jsonPath().getInt("id"), 1);
    }
}
