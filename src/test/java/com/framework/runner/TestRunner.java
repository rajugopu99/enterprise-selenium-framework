package com.framework.runner;

import io.cucumber.testng.*;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.framework.stepdefinitions", "com.framework.hooks"},
    plugin = {"pretty", "html:reports/cucumber.html"}
)
public class TestRunner extends AbstractTestNGCucumberTests {}