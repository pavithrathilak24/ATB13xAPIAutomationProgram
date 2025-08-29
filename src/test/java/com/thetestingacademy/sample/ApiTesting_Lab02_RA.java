package com.thetestingacademy.sample;

import io.restassured.RestAssured;

import java.util.Scanner;

public class ApiTesting_Lab02_RA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the pin code");
        String pincode = sc.next();
        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);


    }
}
