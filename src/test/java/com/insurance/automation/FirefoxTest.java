package com.insurance.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirefoxTest {

    @Test
    public void launchAppOnFirefox() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Verify page title
        Assert.assertTrue(driver.getTitle().contains("ParaBank"), "Title does not match!");

        driver.quit();
    }

    @Test
    public void loginOnFirefox() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Perform login steps
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        // Validate login success
        Assert.assertTrue(driver.getPageSource().contains("Welcome"), "Login failed!");

        driver.quit();
    }
}


