package com.thetestingacademy.sample.ex_04_RestAssured_HTTP_Methods.POST;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class ApiTesting_Lab010_POST_Non_BDDStyle {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    String pincode;

    @Test
    public void test_POST_NONBDDStyle_Create_Token() {
        String payload = "{\n" +
                "\"username\" : \"admin\",\n" +
                "\"password\" : \"password123\"\n" +
                "}";

        System.out.println("------Part1------");
        r=RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/auth");
        r.contentType(ContentType.JSON);
        r.body(payload).log().all();

        System.out.println("-------part2------");
        response=r.when().log().all().post();

        System.out.println("------Part3-------");
        vr=response.then().log().all().statusCode(200);
    }

}
