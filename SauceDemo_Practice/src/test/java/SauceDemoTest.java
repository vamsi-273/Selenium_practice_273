import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class SauceDemoTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void loginAddRemoveCheckoutTest() {

        // 1️⃣ Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.urlContains("inventory"));
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        System.out.println("Login Successful");

        // 2️⃣ Add to Cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();

        // 3️⃣ Click Cart
        driver.findElement(By.className("shopping_cart_link")).click();
        wait.until(ExpectedConditions.urlContains("cart"));

        // 4️⃣ Remove one product
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        // 5️⃣ Checkout
        driver.findElement(By.id("checkout")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));

        driver.findElement(By.id("first-name")).sendKeys("Kalyan");
        driver.findElement(By.id("last-name")).sendKeys("Lion");
        driver.findElement(By.id("postal-code")).sendKeys("534134");
        driver.findElement(By.id("continue")).click();

        // 6️⃣ Finish
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
        driver.findElement(By.id("finish")).click();

        // 7️⃣ Verify Order Success
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header")));
        String successMsg = driver.findElement(By.className("complete-header")).getText();

        Assert.assertEquals(successMsg, "Thank you for your order!");
        System.out.println("Order placed successfully!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
