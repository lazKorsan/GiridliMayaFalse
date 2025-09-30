package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utilities.DatabaseUtility;

import java.util.List;

public class US007_InsertInToTableStepdefinitions {

    String query;
    int affectedRows; // Etkilenen satır sayısını saklamak için eklendi.

    @And("\"{string}\" tablosuna yeni veri eklemek için sorgu hazırlanır")
    public void tablosunaYeniVeriEklemekIcinSorguHazırlanır(String tableName) {
        query = "INSERT INTO " + tableName + "(id, username, password) VALUES (1, 'ahmet', 'PelikanPelikan')";
    }

    @When("Veri ekleme sorgusu çalıştırılır")
    public void veriEklemeSorgusuCalıstırılır() {
        // INSERT işlemi için executeUpdate metodu kullanılıyor.
        affectedRows = DatabaseUtility.executeUpdate(query);
    }

    @Then("Yeni verinin tabloya eklendiği doğrulanır")
    public void yeniVerininTabloyaEklendigiDogrulanır() {
        // Etkilenen satır sayısının 1 olduğu doğrulanıyor.
        Assert.assertEquals("Veri ekleme işlemi başarısız oldu.", 1, affectedRows);
        List<Object> columnData = DatabaseUtility.getColumnData("SELECT * FROM xyzt WHERE username='ahmet'", "username");
        boolean isDataFound = columnData.stream().anyMatch(data -> data.toString().equals("ahmet"));
        Assert.assertTrue("Eklenen yeni veri tabloda bulunamadı.", isDataFound);
    }

    //@And("\"{string}\" tablosundaki veriyi güncellemek için sorgu hazırlanır")
   // public void tablosundakiVeriyiGuncellemekIcinSorguHazırlanır(String tableName) {
     //   query = "UPDATE " + tableName + " SET password = 'newPassword123' WHERE username = 'ahmet'";
    //}

    @When("Veri güncelleme sorgusu çalıştırılır")
    public void veriGuncellemeSorgusuCalıstırılır() {
        // UPDATE işlemi için executeUpdate metodu kullanılıyor.
        affectedRows = DatabaseUtility.executeUpdate(query);
    }

    @Then("Verinin başarıyla güncellendiği doğrulanır")
    public void verininBasarıylaGuncellendigiDogrulanır() {
        // Etkilenen satır sayısının 1 olduğu doğrulanıyor.
        Assert.assertEquals("Veri güncelleme işlemi başarısız oldu.", 1, affectedRows);
        List<Object> columnData = DatabaseUtility.getColumnData("SELECT * FROM xyzt WHERE username='ahmet'", "password");
        boolean isPasswordUpdated = columnData.stream().anyMatch(data -> data.toString().equals("newPassword123"));
        Assert.assertTrue("Veri başarıyla güncellenmedi.", isPasswordUpdated);
    }

    @Given("{string} tablosuna veri girisi icin sorgu hazirlanir")
    public void tablosuna_veri_girisi_icin_sorgu_hazirlanir(String tableName) {

        query = "UPDATE " + tableName + " SET password = 'newPassword123' WHERE username = 'ahmet'";

    }

    @Then("sorguyu calistirir")
    public void sorguyuCalistirir() {
        affectedRows = DatabaseUtility.executeUpdate(query);
    }

    @Given("axBir numaralı sorguyu yapar")
    public void axbirNumaralıSorguyuYapar() {

        String tableName = "xyzt";
        DatabaseUtility.createConnection();

        String query = "INSERT INTO xyzt (id, username, password) VALUES (4, 'aazekeriya', 'aaa4512345');";

        DatabaseUtility.executeUpdate(query);
    }


// < -- ===============================
    @Given("axBir database baglantisi yapilir")
    public void ax_bir_database_baglantisi_yapilir() {
        DatabaseUtility.createConnection();
    }
    @Given("axiki sorgu hazirlanir")
    public void axiki_sorgu_hazirlanir() {

        String query = "INSERT INTO xyzt (id, username, password) VALUES (4, 'seyyah', 'a1412345');";


    }
    @Then("axuc sorgu calistirilir")
    public void axuc_sorgu_calistirilir() {
        DatabaseUtility.executeUpdate(query);
    }
    @Then("axdort database kapatilir")
    public void axdort_database_kapatilir() {
       DatabaseUtility.closeConnection();
    }

    // < -- ============^^^^^^^^^^^^^^^^^^^^^^

    // < -- ============vvvvvvvvvvvvvvvvvvvvv


    @Given("aabir database baglantisi yapilir")
    public void aabir_database_baglantisi_yapilir() {
        DatabaseUtility.createConnection();
    }
    @Then("aaiki sorgu hazirlanir")
    public void aaiki_sorgu_hazirlanir() {
        String query = "INSERT INTO aaxyzt (id, username, password) VALUES (4, 'seyyah', 'a1412345');";

    }
    @Then("aaauc sorgu calistirilir")
    public void aaauc_sorgu_calistirilir() {
        DatabaseUtility.executeUpdate(query);

    }
    @Then("aadort database baglantisi kapatilir")
    public void aadort_database_baglantisi_kapatilir() {
      DatabaseUtility.closeConnection();
    }

// < -- ====================================================


}
