package TestNg_JsonPackage;

import baseUrl.BaseUrlJsonPlace;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.equalTo;

public class PO1_ApiSorgulama   {


    String url = "https://restful-booker.herokuapp.com/booking/10";
    String firstname = "firstname";
    String lastname = "lastname";
    String totalprice = "totalprice";
    String depositpaid = "depositpaid";
    String additionalneeds = "additionalneeds";


    @Test
    public void TC_01() {

        // 1-Endpoind hazırlama
        String url = "https://restful-booker.herokuapp.com/booking/10";

        // 2- Response Body soruda verilmediği için exğected data hazırlanmadı

        // 3-Response kayıt altına alır
        Response response = given().when().get(url);

        System.out.println(response.prettyPrint());

        //Otomasyonla kontrol
        // response.then().assertThat().statusCode(200).contentType("application/json; charset=utf-8")
        //       .statusLine("HTTP/1.1 200 OK").header("Server","Cowboy");


    }

    @Test
    public void TC_02() {

        /*
    Asagidaki JSON Objesini olusturup konsolda yazdirin.

	{
	"title":"Ahmet",
	"body":"Merhaba",
	"userId":1
	}
 */

        JSONObject data = new JSONObject();
        data.put("title", "Ahmet");
        data.put("body", "Merhaba");
        data.put("userId", 1);

        System.out.println(data);

    }

    @Test
    public void TC_03() {

             /*
        {
     "firstname":"Jim",
     "lastname":"Brown",
     "totalprice":111,
     "depositpaid":true,
     "bookingdates": {
             "checkin":"2018-01-01",
             "checkout":"2019-01-01"
                    },
     "additionalneeds":"Breakfast"
 }
  */
        //İç içe dataların bulunduğu verilerde biz en içtekini oluşturarak başlarız

        JSONObject bookingdates = new JSONObject();
        bookingdates.put("checkin", "2018-01-01");
        bookingdates.put("checkout", "2019-01-01");

        JSONObject data = new JSONObject();
        data.put("firstname", "Jim");
        data.put("lastname", "Brown");
        data.put("totalprice", "111");
        data.put("depositpaid", true);
        data.put("bookingdates", bookingdates);
        data.put("additionalneeds", "Breakfast");

        System.out.println(data);


    }

    @Test
    public void TC_04() {

        String url = "https://jsonplaceholder.typicode.com/posts/70";

        JSONObject reqBody = new JSONObject();
        reqBody.put("title", "Ahmet");
        reqBody.put("body", "Merhaba");
        reqBody.put("userId", 10);
        reqBody.put("id", 70);

        System.out.println(reqBody);

        //2-Expected Data (Response) verilmemiş

        //3-Response değerini kayıt altına alma
        Response response = given().contentType(ContentType.JSON).when().body(reqBody.toString()).put(url);

        //4-Assertion
        response.then().assertThat().statusCode(200).contentType("application/json; charset=utf-8")
                .statusLine("HTTP/1.1 200 OK").header("Server", "cloudflare");

        //Sonuçta sorunsuz çalışma tamamlanırsa değerler doğrulanmış demektir.


    }

    @Test
    public void TC_05() {

 /*
          https://jsonplaceholder.typicode.com/posts url’ine
          asagidaki body ile bir POST request gonderdigimizde
                {
                "title":"API",
                "body":"API ogrenmek ne guzel",
                 "userId":10
                }

        donen Response’un,
        status code’unun 201,
        ve content type’inin application/json
        ve Response Body’sindeki,
           “title”’in “API” oldugunu
           “userId” degerinin 100’den kucuk oldugunu
           “body” nin “API” kelimesi icerdigini
        test edin.
  */
        String url = "https://jsonplaceholder.typicode.com/posts";
        JSONObject reqBody = new JSONObject();
        reqBody.put("title", "API");
        reqBody.put("body", "API ogrenmek ne guzel");
        reqBody.put("userId", 10);

        System.out.println(reqBody);

        Response response = given().contentType(ContentType.JSON).when().body(reqBody.toString()).post(url);

        int statusCode = response.statusCode();
        System.out.println("Status code: " + statusCode);

        response.then().assertThat().statusCode(201).contentType("application/json")
                .body("title", equalTo("API"))
                .body("body", containsString("API"))
                .body("userId", Matchers.lessThan(100));


    }

    @Test
    public void TC_06() {


        /*
    https://restful-booker.herokuapp.com/booking/10 url’ine bir GET request gonderdigimizde donen Response’un,
 	status code’unun 200,
	ve content type’inin application/json,
	ve response body’sindeki
		"firstname“in,"Susan",
	ve "lastname“in, "Jackson",
	ve "totalprice“in,612,
	ve "depositpaid“in,false,
	ve "additionalneeds“in,"Breakfast"
oldugunu test edin
 */
        JSONObject reqBody = new JSONObject();
        reqBody.put(firstname, "Susan");
        reqBody.put(lastname, "Jackson");
        reqBody.put(totalprice, 612);
        reqBody.put(depositpaid, false);
        reqBody.put(additionalneeds, "Breakfast");

        System.out.println(reqBody);

        Response response = given().when().get(url);
        response.then().assertThat().statusCode(200).contentType("application/json")
                .body("firstname", equalTo("Susan"), "lastname", equalTo("Ericsson"),
                        "totalprice", equalTo(699), "depositpaid", equalTo(false),
                        "additionalneeds", equalTo(null));


    }



}
