
package com.accenture.automation.utils;

import io.restassured.response.Response;

import static org.testng.Assert.*;

public class ResponseValidator {

    private ResponseValidator() {
    }

    // Validate HTTP status code
    public static void validateStatusCode(Response response, int expectedStatus) {
        assertEquals(response.getStatusCode(), expectedStatus,
                "Unexpected status code");
    }

    // Validate response time
    public static void validateResponseTime(Response response, long maxTime) {
        assertTrue(response.getTime() < maxTime,
                "Response time exceeded " + maxTime + " ms");
    }

    // Validate response body is not empty
    public static void validateResponseBody(Response response) {
        assertNotNull(response.getBody(), "Response body is null");
        assertFalse(response.getBody().asString().isEmpty(),
                "Response body is empty");
    }

    // Validate JSON response content type
    public static void validateContentType(Response response) {
        assertTrue(response.getContentType().contains("application/json"),
                "Response is not JSON");
    }

    // Validate JSON field is not null
    public static void validateJsonField(Response response, String fieldName) {
        Object value = response.jsonPath().get(fieldName);
        assertNotNull(value, "JSON field is missing: " + fieldName);
    }
}
