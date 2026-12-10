package com.madhurima.Practice;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;

public class WaitInPLaywright
{
    public static void main(String[] args)
    {
        Playwright playwright= Playwright.create();
        Browser browser = playwright.chromium().launch( new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext= browser.newContext();
        Page page = browserContext.newPage();

        page.navigate("https://playwrightlab.github.io/index.html?utm_source=chatgpt.com");

        //waitforURL-> usually used after performing any action if that opens a URL"
        page.waitForURL("https://playwrightlab.github.io/index.html?utm_source=chatgpt.com");
        page.waitForLoadState();

        page.getByTestId("delay-select").selectOption("5");

        page.getByText("Load Content").click();
        // waitfortimeout//
        page.waitForTimeout(2000);
        page.getByText(" Content Loaded Successfully!").isVisible();
        //waitForSelector//
        page.waitForSelector("//*[text()=' Content Loaded Successfully!']", new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE));
        page.getByTestId("hide-btn").click();
        Locator locator=page.getByText(" I'm visible!");
        // waitfor//
        locator.waitFor( new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        locator.filter(new Locator.FilterOptions().setHasText("k"));

        page.close();
        browser.close();
        browserContext.close();
        playwright.close();

    }

}
