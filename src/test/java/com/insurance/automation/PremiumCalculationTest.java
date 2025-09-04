package com.insurance.automation;



import org.openqa.selenium.By;

import org.testng.Assert;

import org.testng.annotations.Test;



public class PremiumCalculationTest extends BaseTest {



    @Test

    public void premiumCalculationTest() {

        driver.findElement(By.name("username")).sendKeys("john");

        driver.findElement(By.name("password")).sendKeys("demo");

        driver.findElement(By.xpath("//input[@value='Log In']")).click();



        driver.findElement(By.linkText("Request Loan")).click();

        driver.findElement(By.id("amount")).sendKeys("5000");

        driver.findElement(By.id("downPayment")).sendKeys("1000");

        driver.findElement(By.xpath("//input[@value='Apply Now']")).click();



        boolean loanResult = driver.getPageSource().contains("Loan Request Processed");

        Assert.assertTrue(loanResult, "Premium calculation validation failed!");

    }

}