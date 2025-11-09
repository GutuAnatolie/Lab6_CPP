Feature: Quick View produs
  Scenario: Verificare buton Quick View
    Given utilizatorul acceseaza pagina /mens
    When face hover pe un produs
    And apasa butonul Quick View
    Then este redirectionat pe pagina produsului
