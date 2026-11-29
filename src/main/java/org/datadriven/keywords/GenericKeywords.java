package org.datadriven.keywords;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.ProfilesIni;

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
        driver.get(URL);
    }

    public void click() {

    }

    public void type(String input) {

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
}
