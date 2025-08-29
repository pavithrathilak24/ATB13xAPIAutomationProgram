package com.thetestingacademy.sample.ex_04_RestAssured_HTTP_Methods.PUT;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class ApiTesting_Lab011_PUT_Non_BDDStyle {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    @Test
    public void test_PUT_NON_BDD()
    {
        String bookingid = "3323";
        String token = "04bfb3f6bd0c74c";
        String payload = "{\n" +
                "    \"firstname\" : \"Pavi\",\n" +
                "    \"lastname\" : \"Brown\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";

        r= RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" + bookingid);
        r.contentType(ContentType.JSON);
        //r.header("Cookie", "token=" + token);
        r.cookie("token", token);
        r.body(payload).log().all();

        response=r.when().log().all().put();

        vr=response.then().log().all();
        vr.statusCode(200);
    }

}
