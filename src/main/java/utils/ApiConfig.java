package utils;

import io.restassured.RestAssured;

public class ApiConfig {

    public static void setup(int port) {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
        RestAssured.basePath = "";
    }
}
