package com.thetestingacademy.sample.ex_04_RestAssured_HTTP_Methods.GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class ApiTesting_Lab009_GET_Non_BDDStyle {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    String pincode;
@Test
    public void test_GET_NONBDD()
    {
         pincode = "560048";

        r=RestAssured.given();
        r.baseUri("https://api.zippopotam.us/");
        r.basePath("/IN/" + pincode);

        response=r.when().log().all().get();

        vr=response.then().log().all().statusCode(200);

    }
@Test
    public void test_GET_NONBDD_Negative()
    {
        pincode = "@";

        r=RestAssured.given();
        r.baseUri("https://api.zippopotam.us/");
        r.basePath("/IN/" + pincode);

        response=r.when().log().all().get();
        System.out.println(response.asString());

        vr=response.then().log().all().statusCode(400);
    }
}
