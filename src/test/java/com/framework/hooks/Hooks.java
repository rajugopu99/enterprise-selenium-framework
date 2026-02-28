package com.framework.hooks;

import io.cucumber.java.*;
import com.framework.driver.DriverManager;
import com.framework.config.ConfigReader;

public class Hooks {
    @Before
    public void setup() {
        DriverManager.initDriver();
        DriverManager.getDriver().get(ConfigReader.get("url"));
    }
    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}