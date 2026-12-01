package org.datadriventest.testcases;

import org.datadriven.keywords.ApplicationKeywords;
import org.testng.annotations.Test;

public class CreatePortfolioTest extends ApplicationKeywords {

    /*
        1. Open Target WebPage
        2. Click on Signin Button/Link
        3. Enter Login Details
        4. Click on Submit Button
        5. Verify you're on Portfolio page after login
        6. Click create portfolio link
        7. Enter the portfolio link
        8. click on create portfolio link
    */

    @Test
    public void createPortfolioTest() throws InterruptedException {
        ApplicationKeywords app = new ApplicationKeywords();

        app.openBrowser("chrome");
        app.openURL("https://www.rediff.com/");
        app.click("//*[@id='prof_icon']");
        app.type("login1", "romanreigns900");
        app.type("password", "The7Big@Dog");
        app.click("//button[@class='signin-btn']");
//        app.enterCaptcha("captchaimg"); // Enter captcha manually
        Thread.sleep(30000);
        app.validateTitle("Rediffmail");
//        app.click("");

        app.tearDown();
    }
}
