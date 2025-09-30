
Feature: cucumberda dinamil sorguya dogru
@testillo
  Scenario: cucumberin belini kirmaya yonelik

    Given axBir numaralı sorguyu yapar




  Scenario: cucumberin direnisini kirmakliik

    Given axBir database baglantisi yapilir
    And axiki sorgu hazirlanir
    Then axuc sorgu calistirilir
    And axdort database kapatilir

@aabir
    Scenario: CUCUMber attact contiounsly

      Given  aabir database baglantisi yapilir
      Then  aaiki sorgu hazirlanir
      And aaauc sorgu calistirilir
      And aadort database baglantisi kapatilir