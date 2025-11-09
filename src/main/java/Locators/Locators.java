package Locators;

import org.openqa.selenium.By;

public class Locators {
    public static By productSection = By.cssSelector(".men-pro-item");
    public static By productImageFront = By.cssSelector(".men-thumb-item .pro-image-front");
    public static By addToCartBtn = By.cssSelector(".item-info-product input.button");
    public static By cartIcon = By.cssSelector(".cart");
    public static By productCard = By.cssSelector(".col-md-4");
    public static By priceTag = By.cssSelector(".product .price");
    public static By quickViewButton = By.cssSelector(".quick-view");
    public static By contactName = By.id("name");
    public static By contactEmail = By.id("email");
    public static By contactMessage = By.id("message");
    public static By sendButton = By.id("send");
    public static By menuAbout = By.linkText("About");
    public static By menuMens = By.linkText("Men's wear");
    public static By menuWomens = By.linkText("Women's wear");
    public static By menuContact = By.linkText("Contact");
    public static By menuHome = By.linkText("Home");
    public static By facebookBtn = By.cssSelector(".social .facebook");
    public static By twitterBtn = By.cssSelector(".social .twitter");
    public static By instagramBtn = By.cssSelector(".social .instagram");
    public static By linkedinBtn = By.cssSelector(".social .linkedin");
}
