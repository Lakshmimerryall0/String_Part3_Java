package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Locators_CSS {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vilas\\IdeaProjects\\HRM_PROJECT\\driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
        Thread.sleep(15000);
        //CSS Selectors # - id ; . - class
        driver.findElement(By.cssSelector("#userName")).sendKeys("Vilasini");
        driver.findElement(By.cssSelector("userEmail")).sendKeys("vilashiniftr@gmail.com");
        driver.findElement(By.cssSelector("textarea[id='currentAddress']")).sendKeys("BY CSS");
        driver.findElement(By.cssSelector("textarea[id='permanentAddress']")).sendKeys("Permanenet Addrees");
        driver.findElement(By.cssSelector("button[id='submit']")).click();
    }
}