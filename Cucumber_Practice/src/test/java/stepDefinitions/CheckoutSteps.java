package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import java.time.Duration;

public class CheckoutSteps {

//    WebDriver driver;
//    WebDriverWait wait;
    WebDriver driver;
    WebDriverWait wait;

    public CheckoutSteps() {
        driver = Hooks.driver;
        wait = Hooks.wait;
    }


    @Given("User is on login page")
    public void user_is_on_login_page() {
//        driver = new EdgeDriver();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @When("User enters valid username and password")
    public void user_enters_credentials() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @And("User clicks login button")
    public void user_clicks_login() {
        driver.findElement(By.id("login-button")).click();
        wait.until(ExpectedConditions.urlContains("inventory"));
    }

    @And("User adds products to cart")
    public void user_adds_products() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
    }

    @And("User removes one product")
    public void user_removes_product() {
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
    }

    @And("User proceeds to checkout")
    public void user_proceeds_to_checkout() {
        driver.findElement(By.id("checkout")).click();
    }

    @And("User enters checkout information")
    public void user_enters_information() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));
        driver.findElement(By.id("first-name")).sendKeys("Kalyan");
        driver.findElement(By.id("last-name")).sendKeys("Lion");
        driver.findElement(By.id("postal-code")).sendKeys("534134");
        driver.findElement(By.id("continue")).click();
    }

    @And("User completes the purchase")
    public void user_completes_purchase() {
        driver.findElement(By.id("finish")).click();
    }

    @Then("Order should be placed successfully")
    public void order_success() {
        String message = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(message, "Thank you for your order!");
//        driver.quit();
    }
}
