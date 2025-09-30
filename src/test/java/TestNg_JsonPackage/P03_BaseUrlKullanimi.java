package TestNg_JsonPackage;

import baseUrl.BaseUrlHerOkuApp;

import baseUrl.BaseUrlJsonPlace;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class P03_BaseUrlKullanimi extends BaseUrlJsonPlace  {

    RequestSpecification specRestfull = new RequestSpecBuilder().setBaseUri("https://restful-booker.herokuapp.com").build();

    @Test
    public void TC_01(){

       // specJsonPlace=new RequestSpecBuilder().setBaseUri("https://jsonplaceholder.typicode.com").build();
        specJsonPlace.pathParams("pp1","posts","pp2","44");

        Response response=given().spec(specJsonPlace).when().get("/{pp1}/{pp2}");

        response.then().assertThat().statusCode(200).body("title", Matchers.equalTo("optio dolor molestias sit"));

    }

    @Test
    public void TC_02 (){

       // RequestSpecification specRestfull = new RequestSpecBuilder().setBaseUri("https://restful-booker.herokuapp.com").build();
        specRestfull.pathParam("pp1","booking");

        Response response=given().spec(specRestfull).when().get("/{pp1}");

        response.then().assertThat().statusCode(200).body("size()", Matchers.greaterThan(1200));



    }
}
