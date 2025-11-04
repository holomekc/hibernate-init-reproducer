package org.quarkus;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class FruitResourceTest {
    @Test
    void testHelloEndpoint() {
        given()
                .when().post("/fruit");

        given()
          .when().get("/fruit")
          .then()
             .statusCode(200)
             .body(is("Apple"));
    }

}