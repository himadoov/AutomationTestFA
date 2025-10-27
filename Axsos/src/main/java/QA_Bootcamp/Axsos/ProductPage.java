package QA_Bootcamp.Axsos;

import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    
    // Locators
    private static final String ADD_TO_CART_BUTTON = "//a[text()='Add to cart']";
    
    public ProductPage(WebDriver driver) {
        super(driver);
    }
    
    public void clickAddToCart() {
        click(ADD_TO_CART_BUTTON);
        handleAlert();
    }
}
