package stepDefinitions;

import io.cucumber.java.en.Given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.json.JSONObject;
import utilities.Driver;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.equalTo;

public class US010_WRITEDAtaStepdefinitions {


    @Given("sdferferfer")
    public void sdferferfer() {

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

    @Given("aabir databilgisi dogrulamsi yapilirmaketedir")
    public void aabirDatabilgisiDogrulamsiYapilirmaketedir() {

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

    @Given("jj{int} statuscode assertion yapilir")
    public void jjStatuscodeAssertionYapilir(int arg0) {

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

    @Given("jjbir statuscode assertion yapilir")
    public void jjbirStatuscodeAssertionYapilir() {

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

    @Given("jjiki rezervazyon bilgileri kontrol edilir")
    public void jjikiRezervazyonBilgileriKontrolEdilir() {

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
        String url = "https://restful-booker.herokuapp.com/booking/10";
        JSONObject reqBody = new JSONObject();
        reqBody.put("firstname", "Susan");
        reqBody.put("lastname", "Jackson");
        reqBody.put("totalprice", 612);
        reqBody.put("depositpaid", false);
        reqBody.put("additionalneeds", "Breakfast");

        System.out.println(reqBody);

        Response response = given().when().get(url);
        response.then().assertThat().statusCode(200).contentType("application/json")
                .body("firstname", equalTo("Susan"), "lastname", equalTo("Jones"),
                        "totalprice", equalTo(100), "depositpaid", equalTo(false),
                        "additionalneeds", equalTo(null));


    }


    @Given("api sorgusu ile url acmakliklik")
    public void apiSorgusuIleUrlAcmakliklik() {

        // 1. Adım: Sorgulanacak API'nin endpoint URL'i bir String'e atanır.
        String url = "https://api.nasa.gov/planetary/apod";

        // 2. Adım: API'ye gönderilecek sorgu parametreleri bir JSONObject olarak oluşturulur.
        JSONObject reqBody = new JSONObject();
        reqBody.put("api_key", "3l1aFXgxGFtrwMYHEa6ohTPNAcdPLMWxGPYZrFBg");
        reqBody.put("start_date", "2024-04-01");
        reqBody.put("end_date", "2024-04-01");

        System.out.println("Gönderilen Sorgu Parametreleri:\n" + reqBody);

        // 3. Adım: RestAssured ile API'ye GET isteği gönderilir.
        Response response = given()
                .params(reqBody.toMap())
                .when()
                .get(url);

        // 4. Adım: API'den dönen yanıtın içeriği .prettyPrint() metodu ile konsola yazdırılır.
        System.out.println("API'den Gelen Yanıt:");
        response.prettyPrint();

        // 5. Adım: Yanıt içerisinden istenen bilginin (resim url'i) ayıklanması.
        String imageUrl = response.path("[0].url");
        System.out.println("Ayıklanan Resim URL'i: " + imageUrl);

        Driver.getDriver().get(imageUrl);


    }

}
