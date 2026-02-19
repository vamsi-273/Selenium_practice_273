import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginTest {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.saucedemo.com/");

        // 1. Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 2. Add to Cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();

        // 3. cart click
        driver.findElement(By.className("shopping_cart_link")).click();

        // 4. Remove
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        // 5. checkout
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("Kalyan");
        driver.findElement(By.id("last-name")).sendKeys("Lion");
        driver.findElement(By.id("postal-code")).sendKeys("534134");
        Thread.sleep(2000);

        // 6. continue
        driver.findElement(By.id("continue")).click();
        Thread.sleep(2000);

        // 7. finish
        driver.findElement(By.id("finish")).click();
        Thread.sleep(2000);

        // 8. back to home
        driver.findElement(By.id("back-to-products")).click();

        driver.quit();
    }
}
