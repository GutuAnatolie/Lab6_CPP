package steps;

import io.cucumber.java.en.*;
import Locators.Locators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import static org.junit.Assert.*;

public class QuickViewSteps {


    @When("face hover pe un produs")
    public void hoverPeProdus() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement produs = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.productSection));
        new Actions(Hooks.driver).moveToElement(produs).perform();
    }

    @When("apasa butonul Quick View")
    public void apasaQuickView() {
        Hooks.driver.findElement(Locators.quickViewButton).click();
    }

    @Then("este redirectionat pe pagina produsului")
    public void verificaRedirectionare() {
        assertTrue(Hooks.driver.getCurrentUrl().contains("product"));
    }
}
