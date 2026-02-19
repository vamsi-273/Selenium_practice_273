package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import static org.example.Practice_SW_Testing.Initiate;

public class Select_Items {
    public static void Select_Item(WebDriver driver) throws InterruptedException {
        Initiate(driver);
        driver.findElement(By.xpath("/html/body/app-root/div[2]/app-overview/div[3]/div[2]/div[1]/a[1]/div[1]/img")).click();
        driver.findElement(By.xpath("//*[@id=\"btn-add-to-cart\"]")).click();
        Thread.sleep(3000);
//        driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[5]/a/fa-icon/svg")).click();
//        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(3000);
        Initiate(driver);
        driver.findElement(By.xpath("/html/body/app-root/div[2]/app-overview/div[3]/div[2]/div[1]/a[2]/div[1]/img")).click();
        Thread.sleep(3000);
        driver.quit();
    }
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        // 1. Open the browser
        driver.get("https://practicesoftwaretesting.com/");
        Select_Item(driver);
    }
}
