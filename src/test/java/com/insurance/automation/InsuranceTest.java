package com.insurance.automation;



import org.testng.TestListenerAdapter;

import org.testng.TestNG;



public class InsuranceTest {



    public static void main(String[] args) {

        // Create a TestNG instance

        TestNG testNG = new TestNG();

        

        // Add test classes to the list

        testNG.setTestClasses(new Class[] {

            LoginTest.class,

            PolicyCreationTest.class,

            PremiumCalculationTest.class,

            PolicyRenewalTest.class,

            ClaimsTest.class,

            PaymentTest.class

        });

        

        // Run the tests

        TestListenerAdapter tla = new TestListenerAdapter();

        testNG.addListener(tla);

        testNG.run();

    }

}