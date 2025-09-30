package stepDefinitions;

import com.mysql.cj.Query;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utilities.DatabaseUtility;

public class US006_DeleteTableStepdefinitions {

    String query;


    @Given("Tablo silme sorgusu hazirlanir")
    public void tablo_silme_sorgusu_hazirlanir() {

        String query = "DROP TABLE IF EXISTS aaxyzt;";

    }

    @Then("Tablo silme sorgusu calistirilir")
    public void tablo_silme_sorgusu_calistirilir() {

        DatabaseUtility.executeQuery(query);


    }

}
