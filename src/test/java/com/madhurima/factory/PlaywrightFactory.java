package com.madhurima.factory;

import com.microsoft.playwright.*;
import io.cucumber.java.Scenario;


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

    public void takeScreenshotAfterEveryStep(Scenario scenario)
    {

        //Page page = playwrightFactory.getPage();

        byte[] screenshot = page.screenshot();

        scenario.attach(
                screenshot,
                "image/png",
                "Screenshot - " + scenario.getName()
        );
    }
}