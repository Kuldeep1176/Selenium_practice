package Selenium;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class ImplicitDemo
{
    @Test
    public void searchAppleWatch()
    {

        WebDriver driver = new ChromeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); - Implicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait

        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
       // WebElement title =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt = 'Flipkart']")));
       // System.out.println(title);
        WebElement searchTextBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));

        //searchTextBox.click();


        searchTextBox.sendKeys("Apple watch");
        List<WebElement> appleWatchList =
                wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//div[contains(@aria-label, 'apple watch')]")))
                        .findElements(By.xpath("//div[contains(@aria-label, 'apple watch')]"));
        //findElements(By.xpath("//div[contains(@aria-label, 'apple watch')]"));

        String element ="";
        for(WebElement elementFromList : appleWatchList)
        {
            element = elementFromList.getText();
            if(element.equalsIgnoreCase("Apple watch 11"))
            {
                elementFromList.click();
                break;

            }

        }

        //driver.close();

    }
}
