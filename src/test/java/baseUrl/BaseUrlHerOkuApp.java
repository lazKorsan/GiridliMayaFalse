package baseUrl;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.testng.annotations.BeforeMethod;

public class BaseUrlHerOkuApp {

    protected RequestSpecification specRestfull;

    @BeforeMethod
    public void setup() {
        specRestfull = new RequestSpecBuilder().setBaseUri("https://restful-booker.herokuapp.com").build();
    }

}
