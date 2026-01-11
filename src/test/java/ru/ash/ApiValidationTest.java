package ru.ash;

import com.atlassian.oai.validator.restassured.OpenApiValidationFilter;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;


public class ApiValidationTest {
    private static final OpenApiValidationFilter openApiValidationFilter = new OpenApiValidationFilter("swagger.yaml");

    @Test
    public void testSomeEndpoint() {
        RestAssured.given()
                .filter(openApiValidationFilter)
                .when()
                .get("http://localhost:8081/calc/")
                .then()
                .assertThat()
                .statusCode(200);
    }

    @Test
    public void testSomeEndpoint2() {
        Map<String, Integer> body = new HashMap<>();
        body.put("first", 1);
        body.put("second", 1);
        RestAssured.given()
                .filter(openApiValidationFilter)
                .when()
                .contentType(ContentType.JSON)
                .body(body)
                .post("http://localhost:8081/calc/summarise")
                .then()
                .assertThat()
                .statusCode(200);
    }
}
