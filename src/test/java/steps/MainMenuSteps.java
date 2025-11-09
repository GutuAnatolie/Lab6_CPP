package steps;

import io.cucumber.java.en.*;
import Locators.Locators;

import static org.junit.Assert.*;

public class MainMenuSteps {
    @Given("utilizatorul acceseaza pagina principala")
    public void acceseazaPaginaPrincipala() {
        Hooks.driver.get("https://adoring-pasteur-3ae17d.netlify.app/index.html");
    }

    @When("apasa pe butonul About")
    public void apasaAbout() {
        Hooks.driver.findElement(Locators.menuAbout).click();
    }

    @When("apasa pe butonul Men's wear")
    public void apasaMensWear() {
        Hooks.driver.findElement(Locators.menuMens).click();
    }

    @When("apasa pe butonul Women's wear")
    public void apasaWomensWear() {
        Hooks.driver.findElement(Locators.menuWomens).click();
    }

    @When("apasa pe butonul Contact")
    public void apasaContact() {
        Hooks.driver.findElement(Locators.menuContact).click();
    }

    @Then("fiecare pagina se incarca corect")
    public void verificaPagini() {
        assertNotNull(Hooks.driver.getTitle());
    }
}
