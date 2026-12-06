package org.datadriven.keywords;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperties {

    public static void main(String[] args) throws IOException {
        Properties prop = new Properties();
        FileInputStream fs = new FileInputStream("src/test/resources/Project.properties");
        prop.load(fs);

        System.out.println(prop.getProperty("browser_name"));
    }
}
