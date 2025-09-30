
Feature: SauceDemo Veritabanı İşlemleri

  @deposits
  Scenario: Kullanıcı bilgilerini veritabanından sorgulama


    Given Kullanıcı saucedemo veritabanına bağlanır
    When Kullanıcı "users" tablosunu sorgular
    Then Sonuçların en az bir kayıt içerdiği doğrulanır
    And Veritabanı bağlantısı kapatılır
