Feature: Meniu principal
  Scenario: Navigare prin meniul principal
    Given utilizatorul acceseaza pagina principala
    When apasa pe butonul About
    And apasa pe butonul Men's wear
    And apasa pe butonul Women's wear
    And apasa pe butonul Contact
    Then fiecare pagina se incarca corect
