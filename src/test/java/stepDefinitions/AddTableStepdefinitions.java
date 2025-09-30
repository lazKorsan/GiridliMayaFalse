package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.DatabaseUtility;

public class AddTableStepdefinitions {

    String query;


    @Given("Kullanıcı veritabanına bağlanır")
    public void kullanıcı_veritabanına_bağlanır() {
        DatabaseUtility.createConnection();

    }
    @Given("Yeni bir tablo oluşturmak için SQL sorgusu hazırlanır")
    public void yeni_bir_tablo_oluşturmak_için_sql_sorgusu_hazırlanır() {

        String query = "CREATE TABLE IF NOT EXISTS axxyzt ("
                + "id INT PRIMARY KEY AUTO_INCREMENT,"
                + "username VARCHAR(50) NOT NULL UNIQUE,"
                + "password VARCHAR(50) NOT NULL)";


    }
    @When("Tablo oluşturma sorgusu çalıştırılır")
    public void tablo_oluşturma_sorgusu_çalıştırılır() {

        DatabaseUtility.executeQuery(query);

    }
    @Then("Tablonun başarıyla oluşturulduğu doğrulanır")
    public void tablonun_başarıyla_oluşturulduğu_doğrulanır() {
        DatabaseUtility.closeConnection();


    }

}
