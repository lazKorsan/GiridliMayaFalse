
  Feature: Kullanici xyzt tablosuna veri girmeyi deneyimler
@insertInfo
    Scenario: farkli asamalari gecip tabloya veri ekleyebilmeklik

      Given Kullanıcı veritabanına bağlanır
      And "xyzt" tablosuna veri girisi icin sorgu hazirlanir
      Then sorguyu calistirir
      And Database baglantisi kapatilir.

