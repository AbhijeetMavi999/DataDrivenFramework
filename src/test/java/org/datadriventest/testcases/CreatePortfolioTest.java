package org.datadriventest.testcases;

import org.datadriven.keywords.ApplicationKeywords;
import org.datadriven.keywords.GenericKeywords;
import org.datadriven.keywords.ValidationKeywords;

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

    public void createPortfolioTest() {
        ApplicationKeywords app = new ApplicationKeywords();

        app.openBrowser("chrome");
        app.click();
        app.type("username");
        app.type("password");
        app.click();
        app.validateTitle();
        app.click();
    }
}
