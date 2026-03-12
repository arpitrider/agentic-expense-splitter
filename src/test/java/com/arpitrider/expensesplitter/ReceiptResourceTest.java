package com.arpitrider.expensesplitter;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class ReceiptResourceTest {

    @Test
    void splitReceiptReturnsAllocation() {
        String payload = """
            {
              \"participants\": [\"Alice\", \"Bob\"],
              \"items\": [],
              \"total\": 42.00
            }
            """;

        given()
            .contentType("application/json")
            .body(payload)
        .when()
            .post("/api/receipts/split")
        .then()
            .statusCode(200)
            .body("allocations.size()", is(2));
    }
}
