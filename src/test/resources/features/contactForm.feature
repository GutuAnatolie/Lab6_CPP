Feature: Formular de contact
  Scenario: Verificare trimitere formular
    Given utilizatorul acceseaza pagina /contact
    When completeaza campurile necesare
    And apasa butonul Send
    Then mesajul de confirmare este afisat
