package steps;

import io.cucumber.java.en.*;
import Locators.Locators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class HomePageSteps {

    @Given("utilizatorul deschide pagina principala pentru produse")
    public void acceseazaPaginaProduse() {
        // Deschide homepage-ul
        Hooks.driver.get("https://adoring-pasteur-3ae17d.netlify.app/index.html");
    }

    @When("navigheaza la sectiunea produse")
    public void navigheazaLaProduse() {
        // Așteaptă să apară containerul produsului
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement produs = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Locators.productSection)
        );
        assertTrue(produs.isDisplayed());
    }

    @Then("produsele sunt afisate cu imagine")
    public void verificaProduse() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement imagineFront = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Locators.productImageFront)
        );

        assertTrue(imagineFront.isDisplayed());
    }
}
