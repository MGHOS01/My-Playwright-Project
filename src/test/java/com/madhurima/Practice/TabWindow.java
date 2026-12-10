package com.madhurima.Practice;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import org.testng.Assert;

import java.util.List;

public class TabWindow
{
    public static void main(String[] args)
    {
        Playwright playwright = Playwright.create();
        Browser b = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext bc = b.newContext();
        Page page = bc.newPage();

       page.navigate("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com#section-browser-tabwindow");
       page.getByText("Open Playwright Docs").click();
        page.getByText("Open Playwright Docs").click();
        page.getByText("Open Playwright Docs").click();
        List<Page> tabs= bc.pages();
        Page thirdTab=tabs.get(3);

        Page newWindow= page.waitForPopup(()->
        {
            page.getByText("Open Mobilewright Window").click();
        });

        System.out.println(newWindow.title());

//error-- did not open a new tab-- overlapped the existing one

//        Page fourthtab=thirdTab.waitForPopup(()->
//        {
//            thirdTab.getByText("Get started").click();
//
//        });
//
//        Assert.assertTrue(fourthtab.locator("//*[@id='introduction']").isVisible());


b.close();
playwright.close();


    }
}




