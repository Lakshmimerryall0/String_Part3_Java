package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Locators_XPATH {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vilas\\IdeaProjects\\HRM_PROJECT\\driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
        Thread.sleep(15000);
        //By.xpath
        driver.findElement(By.xpath("//input[@id='userName']")).sendKeys("Jaya");
        driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("Jaya1ftr@gmail.com");
        driver.findElement(By.xpath("//textarea[@id='currentAddress']")).sendKeys("BY XPATH");
        driver.findElement(By.xpath("//textarea[@id='permanentAddress']")).sendKeys("gIRINAGAR Addrees");
        driver.findElement(By.xpath("//button[@id='submit']")).click();
    }
}
