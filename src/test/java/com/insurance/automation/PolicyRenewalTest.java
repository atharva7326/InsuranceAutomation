package com.insurance.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PolicyRenewalTest extends BaseTest {

    @Test
    public void billPayTest() {
        // Step 1: Login
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        // Step 2: Navigate to 'Bill Pay'
        driver.findElement(By.linkText("Bill Pay")).click();

        // Step 3: Fill bill payment form
        driver.findElement(By.name("payee.name")).sendKeys("Electric Company");
        driver.findElement(By.name("payee.address.street")).sendKeys("123 Main St");
        driver.findElement(By.name("payee.address.city")).sendKeys("Pune");
        driver.findElement(By.name("payee.address.state")).sendKeys("MH");
        driver.findElement(By.name("payee.address.zipCode")).sendKeys("411001");
        driver.findElement(By.name("payee.phoneNumber")).sendKeys("1234567890");
        driver.findElement(By.name("payee.accountNumber")).sendKeys("54321");
        driver.findElement(By.name("verifyAccount")).sendKeys("54321");
        driver.findElement(By.name("amount")).sendKeys("500");
        driver.findElement(By.name("fromAccountId")).sendKeys("12345");
        driver.findElement(By.xpath("//input[@value='Send Payment']")).click();

        // Step 4: Verify payment success
        boolean paymentSuccess = driver.getPageSource().contains("Bill Payment Complete");
        Assert.assertTrue(paymentSuccess, "Bill payment failed!");
        System.out.println("billPayTest passed!");
    }

    @Test
    public void verifyBillPayFormFields() {
        // Step 1: Login
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        // Step 2: Navigate to 'Bill Pay'
        driver.findElement(By.linkText("Bill Pay")).click();

        // Step 3: Verify form fields
        Assert.assertTrue(driver.findElement(By.name("payee.name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("payee.address.street")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("payee.accountNumber")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("amount")).isDisplayed());
        System.out.println("verifyBillPayFormFields test passed!");
    }
}
