package com.madhurima.Practice;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class DragAnddrop
{
    public static void main(String[] args)
    {
        Playwright playwright = Playwright.create();
        Browser b = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext bc = b.newContext();
        Page page = bc.newPage();

       page.navigate("https://practice.rcvacademy.com/drag-drop");
       page.waitForTimeout(10000);

        page.evaluate("window.scrollBy(0, 1200)");
        page.mouse().move(8000, 3000);
        //using DragTo
        //source.dragTo(destination);

        //using mouse+highlighting destination
        Locator source=page.getByText("SOURCE");
        Locator destination=page.getByText("DROP HERE");
        source.hover();
        page.mouse().down();
        destination.hover();
        page.mouse().up();
        destination.highlight();


        // using draganddrop

        page.dragAndDrop("#drag-target-box","#drag-source-box");
        page.waitForTimeout(3000);




        b.close();
        playwright.close();

    }
}




