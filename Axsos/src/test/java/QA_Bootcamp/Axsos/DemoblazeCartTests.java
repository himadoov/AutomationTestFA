package QA_Bootcamp.Axsos;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.*;


public class DemoblazeCartTests {
    
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CategoryPage categoryPage;
    
    private static final String BASE_URL = "https://www.demoblaze.com/index.html";
    private static final String USERNAME = "osama1022";
    private static final String PASSWORD = "password";
    
    @BeforeClass
    public void setupClass() {
        WebDriverManager.chromedriver().setup();
    }
    
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        categoryPage = new CategoryPage(driver);
        
        driver.get(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);
    }
    
    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    private void addProductByIndex(int index) {
  
        homePage.clickProductByIndex(index);
        productPage.clickAddToCart();
    }
    
    private void addProductFromCategory(String category, int productIndex) {
        categoryPage.selectCategory(category);
    	

        addProductByIndex(productIndex);
    }
    
    @Test(priority = 1, description = "Verify user can add a product from categories page to cart")
    public void testAddProductFromCategories() {
    	Reporter.log("=== Starting Test: TC-026: Verify user can add a product from categories page to cart === PROCCESSING...", true);

        System.out.println("TC_CART_01: Verify user can add a product from categories page to cart");
        
        
        addProductFromCategory("Laptops", 1);
        
        cartPage.goToCart();
        
        int itemCount = cartPage.getCartItemCount();
        
        Assert.assertTrue(itemCount > 0, "Cart should contain at least one item");
        System.out.println("PASSED: Product successfully added from categories page. Cart has " + itemCount + " item(s)");
        Reporter.log("=== Ending Test: TC-026: Verify user can add a product from categories page to cart === PASS...", true);
    }
    
    @Test(priority = 2, description = "Verify user can add a product directly from home page featured items")
    public void testAddProductFromHomePage() {
    	Reporter.log("=== Starting Test: TC-027 Verify user can add a product directly from home page featured items === PROCCESSING...", true);
        
        cartPage.clearCart();
        
        homePage.goToHome();
        addProductByIndex(1);
        
        cartPage.goToCart();
        int itemCount = cartPage.getCartItemCount();
        
        Assert.assertTrue(itemCount > 0, "Cart should contain at least one item");
        System.out.println("PASSED: Product successfully added from home page. Cart has " + itemCount + " item(s)");
    	Reporter.log("=== Ending Test: TC-027 Product successfully added from home page === PASS...", true);

    }
    
    @Test(priority = 3, description = "Verify cart holds multiple distinct products correctly")
    public void testCartHoldsMultipleProducts() {
    	Reporter.log("=== Starting Test: TC-028 Verify cart holds multiple distinct products correctly === PROCCESSING...", true);

        cartPage.clearCart();
        addProductByIndex(1);
        homePage.goToHome();
        addProductByIndex(2);
        homePage.goToHome();
        addProductByIndex(3);
        cartPage.goToCart();
        int itemCount = cartPage.getCartItemCount();
        Assert.assertTrue(itemCount >= 3, "Cart should contain at least 3 distinct products");
    	Reporter.log("=== Starting Test: TC-028 Cart correctly holds \" + itemCount + \" distinct productsy === Ending...", true);

    }
  
}