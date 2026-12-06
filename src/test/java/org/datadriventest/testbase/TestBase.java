package org.datadriventest.testbase;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class TestBase {

    @BeforeClass
    public void init() {
        System.out.println("Before Method!");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("After Method!");
    }
}
