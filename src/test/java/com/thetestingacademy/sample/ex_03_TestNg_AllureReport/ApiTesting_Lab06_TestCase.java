package com.thetestingacademy.sample.ex_03_TestNg_AllureReport;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class ApiTesting_Lab06_TestCase {
    String pincode;
    //110001
    @Test
    public void test_tc1_pinCode_valid()  {
    pincode = "110048";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);
    }
    //@.#,$,% any special characters
    @Test
    public void test_tc2_pinCode_invalid()  {
        pincode = "@";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);
    }
    //''blank
    @Test
    public void test_tc3_pinCode_invalid()  {
        pincode = " ";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us/")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);

    }
}
