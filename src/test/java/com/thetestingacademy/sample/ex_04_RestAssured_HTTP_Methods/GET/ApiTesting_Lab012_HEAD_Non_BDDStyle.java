package com.thetestingacademy.sample.ex_04_RestAssured_HTTP_Methods.GET;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class ApiTesting_Lab012_HEAD_Non_BDDStyle {
    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    String pincode;
    @Test
    public void test_HEAD_NONBDD()
    {
        pincode = "560048";

        r=RestAssured.given();
        r.baseUri("https://api.zippopotam.us/");
        r.basePath("/IN/" + pincode);

        response=r.when().log().all().get();

        vr=response.then().log().all().statusCode(200);

    }

}
