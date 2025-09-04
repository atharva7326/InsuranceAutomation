package com.insurance.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentTest extends BaseTest {

    @Test
    public void updateContactInfoTest() {
        // Step 1: Login
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        // Step 2: Navigate to 'Update Contact Info'
        driver.findElement(By.linkText("Update Contact Info")).click();

        // Step 3: Fill form
        driver.findElement(By.name("customer.phoneNumber")).clear();
        driver.findElement(By.name("customer.phoneNumber")).sendKeys("9876543210");
        driver.findElement(By.xpath("//input[@value='Update Profile']")).click();

        // Step 4: Verify success
        boolean updateSuccess = driver.getPageSource().contains("Profile Updated");
        Assert.assertTrue(updateSuccess, "Profile update failed!");
        System.out.println("updateContactInfoTest passed!");
    }

    @Test
    public void verifyUpdateContactFormFields() {
        // Step 1: Login
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        // Step 2: Navigate to 'Update Contact Info'
        driver.findElement(By.linkText("Update Contact Info")).click();

        // Step 3: Verify form fields
        Assert.assertTrue(driver.findElement(By.name("customer.firstName")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("customer.lastName")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("customer.address.street")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("customer.phoneNumber")).isDisplayed());
        System.out.println("verifyUpdateContactFormFields test passed!");
    }
}
