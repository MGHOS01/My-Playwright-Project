package com.madhurima.hooks;

import com.madhurima.factory.PlaywrightFactory;
import Utility.JsonReader;
import Utility.TestContext;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import java.io.IOException;
import java.util.Map;

public class Hooks {

    PlaywrightFactory playwrightFactory;
    TestContext testContext;

    public Hooks(PlaywrightFactory playwrightFactory,
                 TestContext testContext) {

        this.playwrightFactory = playwrightFactory;
        this.testContext = testContext;
    }

    @Before
    public void setUp(Scenario scenario)
    {

        playwrightFactory.initBrowser();

        String scenarioName = scenario.getName();

        Map<String, String> testData =
                JsonReader.readJson(scenarioName);

        testContext.setTestData(testData);

    }

    @After
    public void tearDown() {

        playwrightFactory.closeBrowser();
    }
    @AfterStep
    public void takeScreenshot(Scenario scenario) throws IOException {

        playwrightFactory.takeScreenshotAfterEveryStep(scenario);


    }
}