Feature: Afisare produse pe homepage
  Scenario: Verificare afisare produse
    Given utilizatorul deschide pagina principala pentru produse
    When navigheaza la sectiunea produse
    Then produsele sunt afisate cu imagine
