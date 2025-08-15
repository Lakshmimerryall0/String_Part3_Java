package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Linksdemo {
    public static void main(String[] args) throws InterruptedException {


        System.out.println("hello");
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vilas\\IdeaProjects\\HRM_PROJECT\\driver\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.manage().window().maximize();
        driver.get("https://demoqa.com/links");
        Thread.sleep(15000);
        driver.findElement(By.linkText("Home")).click();

        //    driver.findElement(By.id("userName")).sendKeys("Vilasini");
    }
}