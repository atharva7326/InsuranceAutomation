package com.insurance.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PolicyCreationTest extends BaseTest {

    @Test
    public void openNewAccountTest() {
        // Step 1: Login
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        // Step 2: Navigate to 'Open New Account'
        driver.findElement(By.linkText("Open New Account")).click();

        // Step 3: Fill the form
        driver.findElement(By.id("type")).sendKeys("SAVINGS");  // select account type
        driver.findElement(By.id("fromAccountId")).sendKeys("12345"); // existing account
        driver.findElement(By.xpath("//input[@value='Open New Account']")).click();

        // Step 4: Verify success
        boolean accountCreated = driver.getPageSource().contains("Account Opened!");
        Assert.assertTrue(accountCreated, "Account creation failed!");
        System.out.println("openNewAccountTest passed!");
    }

    @Test
    public void verifyNewAccountFormFields() {
        // Step 1: Login
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        // Step 2: Navigate to 'Open New Account'
        driver.findElement(By.linkText("Open New Account")).click();

        // Step 3: Verify fields
        Assert.assertTrue(driver.findElement(By.id("type")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("fromAccountId")).isDisplayed());
        System.out.println("verifyNewAccountFormFields test passed!");
    }
}
