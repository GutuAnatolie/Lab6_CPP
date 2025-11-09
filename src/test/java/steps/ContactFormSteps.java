package steps;

import io.cucumber.java.en.*;
import Locators.Locators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.By;


import static org.junit.Assert.*;

public class ContactFormSteps {
    @Given("utilizatorul acceseaza pagina \\/contact")
    public void acceseazaContact() {
        Hooks.driver.get("https://adoring-pasteur-3ae17d.netlify.app/contact.html");
    }

    @When("completeaza campurile necesare")
    public void completeazaFormular() {
        Hooks.driver.findElement(Locators.contactName).sendKeys("Anatolie");
        Hooks.driver.findElement(Locators.contactEmail).sendKeys("anatolie@test.com");
        Hooks.driver.findElement(Locators.contactMessage).sendKeys("Mesaj de test");
    }

    @When("apasa butonul Send")
    public void trimiteFormular() {
        Hooks.driver.findElement(Locators.sendButton).click();
    }

    @Then("mesajul de confirmare este afisat")
    public void verificaMesaj() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement confirm = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmation")));
        assertTrue(confirm.isDisplayed());
    }
}
