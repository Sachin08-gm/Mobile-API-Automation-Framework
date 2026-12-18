
package com.accenture.automation.tests;

import com.accenture.automation.clients.ApiClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class PatchUserTest {

    @Test
    public void verifyPatchUserAPI() {

        String requestBody = """
                {
                    "name": "Sachin PATCH Updated"
                }
                """;

        Response response = ApiClient.getRequestSpec()
                .body(requestBody)
                .when()
                .patch("/users/1");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        response.prettyPrint();

        // Validate response status
        assertEquals(response.getStatusCode(), 200);

        // Validate only the updated field
        assertEquals(
                response.jsonPath().getString("name"),
                "Sachin PATCH Updated"
        );

        assertEquals(response.jsonPath().getInt("id"), 1);
    }
}
