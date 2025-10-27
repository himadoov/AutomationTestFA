package QA_Bootcamp.Axsos;

import org.openqa.selenium.WebDriver;

public class CategoryPage extends BasePage {
    
    // Locators
    private static final String CATEGORY_LINK_TEMPLATE = "//a[@id='itemc' and text()='Laptops']";
    
    public CategoryPage(WebDriver driver) {
        super(driver);
    }
    
    public void selectCategory(String categoryName) {
    	System.out.println(String.format(CATEGORY_LINK_TEMPLATE, categoryName));
        click(String.format(CATEGORY_LINK_TEMPLATE, categoryName));
        waitFor(2000);
    }
}
