
package com.vijay.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

public class ReqResApiTest {

    // Base URL of ReqRes API
    private static final String BASE_URL = "https://reqres.in";

    // ReqRes demo API key
    private static final String API_KEY = "reqres-free-v1";

    // Test 1: Successful GET request
    @Test
    public void testGetUsers() {

        Response response =
                given()
                        .header("x-api-key", API_KEY)
                        .baseUri(BASE_URL)
                        .when()
                        .get("/api/users?page=2")
                        .then()
                        .extract().response();

        System.out.println("GET Response:");
        response.prettyPrint();

        // Verify status code
        assertEquals(response.statusCode(), 200);

        // Verify response body structure
        assertNotNull(response.jsonPath().get("page"));

        List<Map<String, Object>> users =
                response.jsonPath().getList("data");

        assertNotNull(users);
        assertFalse(users.isEmpty());

        // Verify user object fields
        assertNotNull(users.get(0).get("id"));
        assertNotNull(users.get(0).get("email"));
        assertNotNull(users.get(0).get("first_name"));
        assertNotNull(users.get(0).get("last_name"));
        assertNotNull(users.get(0).get("avatar"));
    }

    // Test 2: Successful POST request
    @Test
    public void testCreateUser() {

        String requestBody =
                "{ \"name\": \"Vijay\", \"job\": \"QA Tester\" }";

        Response response =
                given()
                        .header("x-api-key", API_KEY)
                        .baseUri(BASE_URL)
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post("/api/users")
                        .then()
                        .extract().response();

        System.out.println("POST Response:");
        response.prettyPrint();

        // Verify status code
        assertEquals(response.statusCode(), 201);

        // Verify response body
        assertEquals(response.jsonPath().getString("name"), "Vijay");
        assertEquals(response.jsonPath().getString("job"), "QA Tester");

        assertNotNull(response.jsonPath().getString("id"));
        assertNotNull(response.jsonPath().getString("createdAt"));
    }

    // Test 3: Invalid request - Missing password
    @Test
    public void testRegisterWithoutPassword() {

        String requestBody =
                "{ \"email\": \"test@example.com\" }";

        Response response =
                given()
                        .header("x-api-key", API_KEY)
                        .baseUri(BASE_URL)
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post("/api/register")
                        .then()
                        .extract().response();

        System.out.println("Invalid Request Response:");
        response.prettyPrint();

        // Verify error status code
        assertEquals(response.statusCode(), 400);

        // Verify error response shape
        assertNotNull(response.jsonPath().getString("error"));
    }

    // Test 4: 404 - User Not Found
    @Test
    public void testUserNotFound() {

        Response response =
                given()
                        .header("x-api-key", API_KEY)
                        .baseUri(BASE_URL)
                        .when()
                        .get("/api/users/23")
                        .then()
                        .extract().response();

        System.out.println("404 Response:");
        response.prettyPrint();

        // Verify 404 status
        assertEquals(response.statusCode(), 404);

        // Verify response body is an empty JSON object
        Map<String, Object> body =
                response.jsonPath().getMap("$");

        assertNotNull(body);
        assertTrue(body.isEmpty());
    }
}
