package QA_Bootcamp.Axsos;

import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    
    // Locators
    private static final String HOME_LINK = "//*[@id=\"navbarExample\"]/ul/li[1]/a";
    private static final String PRODUCT_LINK_TEMPLATE = "(//a[@class='hrefch'])[%d]";
    private static final String PRODUCT_NAME_TEMPLATE = "(//a[@class='hrefch'])[%d]";
    private static final String PRODUCT_PRICE_TEMPLATE = "(//h5)[%d]";
    private static final String ALL_PRODUCTS = "//a[@class='hrefch']";
    
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    public void goToHome() {
        click(HOME_LINK);
        waitFor(2000);
    }
    
    public void clickProductByIndex(int index) {
    	System.out.println("Test1");

        click(String.format(PRODUCT_LINK_TEMPLATE, index));
        
    	System.out.println("Test2");

        waitFor(2000);
    }
    
    public String getProductName(int index) {
        return getText(String.format(PRODUCT_NAME_TEMPLATE, index));
    }
    
    public String getProductPrice(int index) {
        return getText(String.format(PRODUCT_PRICE_TEMPLATE, index));
    }
    
    public int getProductCount() {
        return findAll(ALL_PRODUCTS).size();
    }
}
