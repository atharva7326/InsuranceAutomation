package com.insurance.automation;



import org.openqa.selenium.By;

import org.testng.Assert;

import org.testng.annotations.Test;



public class ClaimsTest extends BaseTest {



    @Test

    public void claimsSubmissionTest() {

        driver.findElement(By.name("username")).sendKeys("john");

        driver.findElement(By.name("password")).sendKeys("demo");

        driver.findElement(By.xpath("//input[@value='Log In']")).click();



        driver.findElement(By.linkText("Request Loan")).click();

        driver.findElement(By.id("amount")).sendKeys("2000");

        driver.findElement(By.id("downPayment")).sendKeys("200");

        driver.findElement(By.xpath("//input[@value='Apply Now']")).click();



        boolean claimSubmitted = driver.getPageSource().contains("Loan Request Processed");

        Assert.assertTrue(claimSubmitted, "Claim submission failed!");

    }

}