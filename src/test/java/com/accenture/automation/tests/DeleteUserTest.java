
package com.accenture.automation.tests;

import com.accenture.automation.clients.ApiClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DeleteUserTest {

    @Test
    public void verifyDeleteUserAPI() {

        Response response = ApiClient.getRequestSpec()
                .when()
                .delete("/users/1");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        response.prettyPrint();

        // Validate delete response
        assertEquals(response.getStatusCode(), 200);

        System.out.println("User deleted successfully.");
    }
}
