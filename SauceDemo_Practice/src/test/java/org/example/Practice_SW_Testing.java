package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Practice_SW_Testing {
    public static void Initiate(WebDriver driver){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // 2. Select Dropdown
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("form-select"))
        );
        Select select = new Select(dropdown);
        select.selectByIndex(3);

        // 3. slider movement
        // 3.1 Move min slider
//        WebElement minSlider = driver.findElement(By.cssSelector(".ngx-slider-pointer-min"));
//        Actions action1 = new Actions(driver);
//        action1.dragAndDropBy(minSlider, 50, 0).perform();
//        Thread.sleep(3000);

        // 3.2 Move max slider
        WebElement maxSlider = driver.findElement(By.cssSelector(".ngx-slider-pointer-max"));
        Actions action2 = new Actions(driver);
        action2.dragAndDropBy(maxSlider, 100, 0).perform();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

//        int i=0;
//        while(i<5) {
//            action2.dragAndDropBy(maxSlider, 10, 0).perform();
//            action2.dragAndDropBy(maxSlider, -5, 0).perform();
//            i++;
//            Thread.sleep(3000);
//        }

        // 3.3 Move Dynamically
//        WebElement sliderBar = driver.findElement(By.cssSelector(".ngx-slider-full-bar"));
//        WebElement minSlider = driver.findElement(By.cssSelector(".ngx-slider-pointer-min"));
//        int width = sliderBar.getSize().getWidth();
//        // Calculate move offset (example: move to 50)
//        int targetValue = 50;
//        int maxValue = 200;
//        int moveBy = (width * targetValue) / maxValue;
//        Actions action = new Actions(driver);
//        action.clickAndHold(minSlider)
//                .moveByOffset(moveBy, 0)
//                .release()
//                .perform();

        // 4. select checkbox
        driver.findElement(By.cssSelector("#filters > fieldset:nth-child(19) > div > label > input")).click();


        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String args[]){
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        // 1. Open the browser
        driver.get("https://practicesoftwaretesting.com/");
        Initiate(driver);
    }
}
