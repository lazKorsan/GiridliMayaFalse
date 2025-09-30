
Feature: Veritabanı İşlemleri
  Bu özellik, veritabanı tablo oluşturma, veri ekleme ve güncelleme senaryolarını içerir.

  @addTable
  Scenario: Veritabanına yeni bir tablo eklenmesi
    Given Kullanıcı veritabanına bağlanır
    And Yeni bir tablo oluşturmak için SQL sorgusu hazırlanır
    When Tablo oluşturma sorgusu çalıştırılır
    Then Tablonun başarıyla oluşturulduğu doğrulanır
    And Veritabanı bağlantısı kapatılır

  @insertData
  Scenario: Tabloya yeni veri ekleme
    Given Kullanıcı veritabanına bağlanır
    And "xyzt" tablosuna yeni veri eklemek için sorgu hazırlanır
    When Veri ekleme sorgusu çalıştırılır
    Then Yeni verinin tabloya eklendiği doğrulanır
    And Veritabanı bağlantısı kapatılır

  @updateData
  Scenario: Tablodaki veriyi güncelleme
    Given Kullanıcı veritabanına bağlanır
    And "xyzt" tablosundaki veriyi güncellemek için sorgu hazırlanır
    When Veri güncelleme sorgusu çalıştırılır
    Then Verinin başarıyla güncellendiği doğrulanır
    And Veritabanı bağlantısı kapatılır
