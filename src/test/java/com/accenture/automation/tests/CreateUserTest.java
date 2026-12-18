
package com.accenture.automation.tests;

import com.accenture.automation.endpoints.Endpoints;
import com.accenture.automation.models.UserRequest;
import com.accenture.automation.models.UserResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class CreateUserTest extends BaseTest {

    @Test
    public void verifyCreateUserAPI() {

        // Create request object
        UserRequest user = new UserRequest(
                "Sachin",
                "sachin_gm",
                "sachin@example.com"
        );

        // Send POST request
        Response response = RestAssured
                .given()
                .body(user)
                .when()
                .post(Endpoints.USERS);

        System.out.println("Status Code: " + response.getStatusCode());
        response.prettyPrint();

        // Deserialize JSON response into Java object
        UserResponse userResponse =
                response.as(UserResponse.class);

        // Validate response
        assertEquals(response.getStatusCode(), 201);
        assertEquals(userResponse.getName(), "Sachin");
        assertEquals(userResponse.getUsername(), "sachin_gm");
        assertNotNull(userResponse.getId());

        System.out.println("Created User ID: " + userResponse.getId());
    }
}
