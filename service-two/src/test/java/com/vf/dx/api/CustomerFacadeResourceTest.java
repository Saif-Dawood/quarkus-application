package com.vf.dx.api;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;


@QuarkusTest
class CustomerFacadeResourceTest {

    @Test
    void callsServiceOne() {
        // For a pure unit test you'd mock the AccountClient
        // For an IT, run service-one on 8080 first (or wiremock).
        given()
            .when().get("/customers/123/account")
            .then()
                .statusCode(200);
    }
}
