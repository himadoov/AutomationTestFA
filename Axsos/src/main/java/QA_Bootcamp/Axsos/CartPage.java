package QA_Bootcamp.Axsos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {
    
    // Locators
    private static final String CART_LINK = "//a[text()='Cart']";
    private static final String CART_ITEMS = "//tbody/tr";
    private static final String DELETE_BUTTONS = "//a[text()='Delete']";
    private static final String CART_PRODUCT_NAME_TEMPLATE = "//tbody/tr[%d]/td[2]";
    private static final String CART_PRODUCT_PRICE_TEMPLATE = "//tbody/tr[%d]/td[3]";
    private static final String TOTAL_PRICE = "//h2[@id='totalp']";
    
    public CartPage(WebDriver driver) {
        super(driver);
    }
    
    public void goToCart() {
        click(CART_LINK);
        waitFor(2000);
    }
    
    public int getCartItemCount() {
        return findAll(CART_ITEMS).size();
    }
    
    public void clearCart() {
        goToCart();
        List<WebElement> deleteButtons = findAll(DELETE_BUTTONS);
        for (WebElement button : deleteButtons) {
            button.click();
            waitFor(500);
        }
    }
    
    public String getCartProductName(int rowIndex) {
        return getText(String.format(CART_PRODUCT_NAME_TEMPLATE, rowIndex));
    }
    
    public String getCartProductPrice(int rowIndex) {
        return getText(String.format(CART_PRODUCT_PRICE_TEMPLATE, rowIndex));
    }
    
    public boolean isTotalDisplayed() {
        return findAll(TOTAL_PRICE).size() > 0;
    }
}
