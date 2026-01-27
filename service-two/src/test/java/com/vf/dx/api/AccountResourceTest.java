package com.vf.dx.api;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;


@QuarkusTest
class AccountResourceTest {

    @Test
    void getById_returnsAccount() {
        given()
            .when().get("/accounts/123")
            .then()
                .statusCode(200)
                .body("id", is("123"))
                .body("segment", is("PREPAID"));
    }
}
