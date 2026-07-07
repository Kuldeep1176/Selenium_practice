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

import java.util.concurrent.TimeUnit;

public class FirstTestCase
{
    static void main(String[] args)
    {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        String title = driver.getTitle();
        System.out.println(title);
        //driver.findElement(By.id(nav-link-accountList-nav-line-1)).click();
        driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("phone");
        driver.findElement(By.xpath("//*[@type = \"submit\"]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        try
        {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlContains("https://demo.nopcommerce.com/search?q=phone"));
            driver.wait(100);

            driver.findElement(By.xpath("//*[@type = \"checkbox\"]")).click();


        }
        catch(Exception noSuchElementException)
        {
            System.out.println("Element not found");
            //driver.close();
        }

    }
}
