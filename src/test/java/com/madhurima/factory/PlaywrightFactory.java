package com.madhurima.factory;

import com.microsoft.playwright.*;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class PlaywrightFactory
{   private Browser browser;
    private BrowserContext browserContext;
    private Page page;
    private Playwright playwright;


    public void initBrowser()
    {
      playwright= Playwright.create();
      browser= playwright.chromium().launch( new BrowserType.LaunchOptions().setHeadless(false));
      browserContext= browser.newContext();
      page= browserContext.newPage();
        page.navigate("https://practice.rcvacademy.com/");
        page.waitForURL("https://practice.rcvacademy.com/");
    }
    public void closeBrowser()
    {
        page.close();
        browserContext.close();
        browser.close();
        playwright.close();
    }
    public Page getPage()
    {
        return page;
    }

    @AfterStep
    public void takeScreenshotAfterEveryStep(Scenario scenario) throws IOException {

        byte[] screenshot = page.screenshot();

        // Create a folder for each scenario
        String scenarioName = scenario.getName()
                .replaceAll("[^a-zA-Z0-9-_]", "_");

        Path screenshotFolder = Paths.get(
                "target", "screenshots", scenarioName
        );

        Files.createDirectories(screenshotFolder);

        // Save screenshot as PNG
        String fileName = "step_" + System.currentTimeMillis() + ".png";

        Path screenshotPath = screenshotFolder.resolve(fileName);

        Files.write(screenshotPath, screenshot);

        // Attach screenshot to Cucumber HTML report
        scenario.attach(
                screenshot,
                "image/png",
                "Screenshot - " + scenario.getName()
        );
    }
}