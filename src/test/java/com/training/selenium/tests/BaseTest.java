package com.training.selenium.tests;

import com.training.selenium.pages.LoginPage;
import com.training.selenium.utils.ConfigReader;
import com.training.selenium.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Day 5: Centralised driver setup/teardown so individual test classes never
 * repeat this boilerplate. Every test class in this project extends BaseTest.
 */
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.getInstance().getUrl());
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    protected LoginPage loginPage() {
        return new LoginPage(driver);
    }
}
