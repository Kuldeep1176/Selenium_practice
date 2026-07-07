package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumpractice77 {
    static void main()
    {
        WebDriver driver =  new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        //added comment

    }
}
