package com.example.automationtestingbasics.stepdefinitions;

import com.example.automationtestingbasics.base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    public static BaseTest baseTest = new BaseTest();

    @Before(order = 0)
    public void setUp() {
        baseTest.setupExtent();
        baseTest.setUpDriver();
    }

    @After(order = 0)
    public void tearDown() {
        baseTest.tearDownDriver();
        baseTest.tearDownExtent();
    }
}
