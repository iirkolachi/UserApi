package client;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserClient {

    public Response getAllUsers() {
        return given()
                .when()
                .get("/users");
    }

    public Response getUsersByAge(int age) {
        return given()
                .queryParam("age", age)
                .when()
                .get("/users");
    }

    public Response getUsersByGender(String gender) {
        return given()
                .queryParam("gender", gender)
                .when()
                .get("/users");
    }

    public Response getUsersWithError() {
        return given()
                .queryParam("error", true)
                .when()
                .get("/users");
    }
}
