package com.redbus.runners;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.redbus.steps", "com.redbus.core"},
    plugin = {
        "pretty",
        "html:target/cucumber-report.html",
        "json:target/cucumber.json"
    },
    monochrome = true,
    tags = "@sanity or @regression"
)
public class CucumberTestRunner extends AbstractTestNGCucumberTests { }