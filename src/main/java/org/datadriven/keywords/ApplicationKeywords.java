package org.datadriven.keywords;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ApplicationKeywords extends ValidationKeywords {

    public ApplicationKeywords() {
        prop = new Properties();
        try {
        FileInputStream fs = new FileInputStream("src/test/resources/Project.properties");
            prop.load(fs);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void login() {

    }

    public void selectDate() {

    }
}
