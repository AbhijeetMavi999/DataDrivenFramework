package org.datadriven.keywords;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.ProfilesIni;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Properties;

public class GenericKeywords {
    public WebDriver driver = null;
    public Properties prop;

    public void openBrowser(String browserKey) {
        String browserName = prop.getProperty(browserKey);
        if (browserKey.equalsIgnoreCase(browserName)) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized", "--disable-infobars");
            options.addArguments("--disable-extensions");
            options.addArguments("--incognito");
            options.addArguments("--disable-notifications");
            options.addArguments("ignore-ceritifcate-erros");

            driver = new ChromeDriver(options);
        } else if (browserKey.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            ProfilesIni profiles = new ProfilesIni();
            FirefoxProfile ffProfile = profiles.getProfile("TestUser");

            ffProfile.setPreference("dom.webnotifications.enabled", false);
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
    }

    public void openURL(String URLKey) {
        System.out.println("Opening Web URL : " + prop.getProperty(URLKey));
        driver.get(prop.getProperty(URLKey));
    }

    public void click(String locator) {
        System.out.println("Perform click on Locator : " + locator);
        getElement(locator).click();
//        driver.findElement(By.xpath(locator)).click();
    }

    public void type(String locator, String value) {
        System.out.println("Typing text : " + value + " - In Locator : " + locator);
        WebElement element = getElement(prop.getProperty(locator));
        element.sendKeys(prop.getProperty(value));
//        driver.findElement(By.id(locator)).sendKeys(value);
    }

    public void enterCaptcha(String locator) throws InterruptedException {
        System.out.println("Given Captcha Locator : " + locator);
        Thread.sleep(5000);
    }

    public WebElement getElement(String locator) {
        // Element is present
        if(!isElementPresent(locator)) {
            System.out.println("Element is not present");
        }
        // Element is visible
        if(!isElementVisible(locator)) {
            System.out.println("Element is not visible");
        }

        WebElement element = driver.findElement(By.xpath(locator));
        return element;
    }

    public boolean isElementPresent(String locator) {
        // Check if element is present in the DOM
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locator)));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean isElementVisible(String locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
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
