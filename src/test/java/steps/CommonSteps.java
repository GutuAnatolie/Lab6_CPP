package steps;

import io.cucumber.java.en.Given;

public class CommonSteps {
    @Given("utilizatorul acceseaza pagina mens")
    public void acceseazaMens() {
        Hooks.driver.get("https://adoring-pasteur-3ae17d.netlify.app/mens.html");
    }
}
