Feature: Adaugare produs in cos
  Scenario: Verificare adaugare produs
    Given utilizatorul acceseaza pagina mens
    When selecteaza un produs
    And apasa butonul Add to cart
    Then produsul apare in cos
