package com.insurance.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        // Assert page title or URL to verify login
        Assert.assertTrue(driver.getTitle().contains("ParaBank") || 
                          driver.getCurrentUrl().contains("overview.htm"));
        System.out.println("Login test passed!");
    }
}
