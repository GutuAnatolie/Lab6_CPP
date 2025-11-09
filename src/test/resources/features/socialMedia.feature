Feature: Social media links
  Scenario: Verificare redirectionare catre retele sociale
    Given utilizatorul acceseaza pagina /about
    When apasa pe butonul Facebook
    And apasa pe butonul Twitter
    And apasa pe butonul Instagram
    And apasa pe butonul Linkedin
    Then utilizatorul este redirectionat catre paginile corecte
