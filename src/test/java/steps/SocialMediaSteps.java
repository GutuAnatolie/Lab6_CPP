package steps;

import io.cucumber.java.en.*;
import Locators.Locators;

import static org.junit.Assert.*;

public class SocialMediaSteps {
    @Given("utilizatorul acceseaza pagina \\/about")
    public void acceseazaAbout() {
        Hooks.driver.get("https://adoring-pasteur-3ae17d.netlify.app/about.html");
    }

    @When("apasa pe butonul Facebook")
    public void apasaFacebook() {
        Hooks.driver.findElement(Locators.facebookBtn).click();
    }

    @When("apasa pe butonul Twitter")
    public void apasaTwitter() {
        Hooks.driver.findElement(Locators.twitterBtn).click();
    }

    @When("apasa pe butonul Instagram")
    public void apasaInstagram() {
        Hooks.driver.findElement(Locators.instagramBtn).click();
    }

    @When("apasa pe butonul Linkedin")
    public void apasaLinkedin() {
        Hooks.driver.findElement(Locators.linkedinBtn).click();
    }

    @Then("utilizatorul este redirectionat catre paginile corecte")
    public void verificaRedirectionari() {
        assertTrue(Hooks.driver.getWindowHandles().size() > 1);
    }
}
