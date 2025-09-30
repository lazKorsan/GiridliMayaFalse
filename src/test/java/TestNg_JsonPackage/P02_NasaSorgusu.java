package TestNg_JsonPackage;

import io.restassured.response.Response;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import utilities.Driver;

import static io.restassured.RestAssured.given;

public class P02_NasaSorgusu {

    // Class seviyesinde bir WebDriver değişkenine artık ihtiyacımız yok,
    // çünkü Driver class'ı bunu bizim için yönetecek.

    @Test(description = "Bu test RestAssured kullanarak bir API sorgusu yapar ve WebDriver kullanmaz.")
    public void TC_01() {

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

    @Test(description = "Bu test Selenium WebDriver kullanarak bir tarayıcı açar.")
    public void TC_02() {
        // Framework'ün merkezi Driver class'ından WebDriver objesini alıyoruz.
        // Driver.getDriver() metodu, configuration.properties dosyasındaki 'isRemote=true' ayarını okuyacak
        // ve RemoteWebDriver'ı otomatik olarak başlatacaktır.
        WebDriver driver = Driver.getDriver();

        driver.get("https://www.google.com");
        System.out.println("Google anasayfası açıldı. Sayfa başlığı: " + driver.getTitle());

        // Test bittikten sonra tarayıcıyı kapatmak için AfterMethod'u kullanacağız.
    }

    @AfterMethod
    public void tearDown() {
        // Her test metodu bittikten sonra çalışır.
        // Driver class'ı, açık bir driver olup olmadığını kontrol eder ve varsa kapatır.
        Driver.closeDriver();
    }
}
