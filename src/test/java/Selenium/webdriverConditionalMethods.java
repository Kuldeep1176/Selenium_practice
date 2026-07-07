package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.*;

public class webdriverConditionalMethods
{
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        driver.wait(500);
        boolean bool = driver.findElement(By.xpath("//img[@alt = 'nopCommerce demo store']")).isDisplayed();
        System.out.println(bool);

        // Register
        driver.findElement(By.xpath("//a[text() = \"Register\"]")).click();
        String str = driver.getWindowHandle();
        System.out.println(str);

    }

}
