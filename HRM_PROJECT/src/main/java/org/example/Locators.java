package org.example;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Locators
{

    public static void main(String[] args) throws InterruptedException {
        System.out.println("hello");
        System.setProperty("webdriver.chrome.driver","C:\\Users\\vilas\\IdeaProjects\\HRM_PROJECT\\driver\\chromedriver.exe");

        WebDriver driver=new ChromeDriver();

        //  driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("Vilasini");
        driver.findElement(By.id("userEmail")).sendKeys("vilashiniftr@gmail.com");
        //  driver.findElement(By.xpath("//textarea[@id='currentAddress']")).sendKeys("TEXTTTTTTTT");
        driver.findElement(By.cssSelector("textarea[id='currentAddress']")).sendKeys("BY CSS");

        driver.findElement(By.xpath("//textarea[@id='permanentAddress']")).sendKeys("Permanenet Addrees");
        driver.findElement(By.cssSelector("button[id='submit']")).click();
//        Thread.sleep(5000);
//        driver.close();

    }

}


