
package com.accenture.automation.tests;

import com.accenture.automation.clients.ApiClient;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public void setupAPI() {

        RestAssured.requestSpecification =
                ApiClient.getRequestSpec();

        System.out.println("API Framework Initialized");
    }
}
