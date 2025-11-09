package steps;

import io.cucumber.java.en.*;
import Locators.Locators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import static org.junit.Assert.*;

public class AddToCartSteps {


    @When("selecteaza un produs")
    public void selecteazaProdus() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement produs = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.productCard));
        assertTrue(produs.isDisplayed());
    }

    @When("apasa butonul Add to cart")
    public void apasaAddToCart() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(Locators.addToCartBtn));
        addBtn.click();
    }

    @Then("produsul apare in cos")
    public void verificaCosul() {
        WebElement cos = Hooks.driver.findElement(Locators.cartIcon);
        assertTrue(cos.isDisplayed());
    }
}
