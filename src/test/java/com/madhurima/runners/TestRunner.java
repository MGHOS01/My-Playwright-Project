
package com.madhurima.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",

        glue = {
                "com.madhurima.stepDefinitions",
                "com.madhurima.hooks"
        },

        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber-report.json",
                "timeline:target/cucumber-timeline"
        },

        monochrome = true,

        tags = "@LoginTest or @RegisterTest"
)

public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios()
    {
        return super.scenarios();
    }
}
