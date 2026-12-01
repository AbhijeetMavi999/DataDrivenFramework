package org.datadriven.keywords;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.ProfilesIni;
import org.testng.annotations.AfterClass;

import java.util.Scanner;

public class GenericKeywords {
    public WebDriver driver = null;

    public void openBrowser(String browser) {
        if(browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized", "--disable-infobars");
            options.addArguments("--disable-extensions");
            options.addArguments("--incognito");
            options.addArguments("--disable-notifications");
            options.addArguments("ignore-ceritifcate-erros");

            driver = new ChromeDriver(options);
        } else if(browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            ProfilesIni profiles = new ProfilesIni();
            FirefoxProfile ffProfile = profiles.getProfile("TestUser");

            ffProfile.setPreference("dom.webnotifications.enabled", false);
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
    }

    public void openURL(String URL) {
        System.out.println("Opening Web URL : "+URL);
        driver.get(URL);
    }

    public void click(String locator) {
        System.out.println("Perform click on Locator : "+locator);
        driver.findElement(By.xpath(locator)).click();
    }

    public void type(String locator, String value) {
        System.out.println("Typing text : "+value+ " - In Locator : " +locator);
        driver.findElement(By.id(locator)).sendKeys(value);
    }

    public void enterCaptcha(String locator) throws InterruptedException {
        System.out.println("Given Captcha Locator : "+locator);
        Thread.sleep(5000);
    }

    public void select() {

    }

    public void getText() {

    }

    public void navigate() {

    }

    public void acceptAlert() {

    }

    public void dismissAlert() {

    }

    public void tearDown() {
        driver.quit();
    }
}
