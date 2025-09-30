
  Feature:
    @DeleteTable
    Scenario:

      Given Database baglantisi olusturulur.
      And Tablo silme sorgusu hazirlanir
      Then Tablo silme sorgusu calistirilir
      When Database baglantisi kapatilir.