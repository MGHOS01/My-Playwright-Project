package com.madhurima.Practice;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

public class AlertHandle
{
    public static void main(String[] args)
    {
        Playwright playwright = Playwright.create();
        Browser b = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext bc = b.newContext();
        Page page = bc.newPage();

       page.navigate("https://practice.rcvacademy.com/notifications");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Show success notification")).click();
        page.waitForTimeout(3000);

        page.onceDialog(dialog ->
        {
            System.out.println(dialog.type());
        });
        page.onDialog(dialog->{dialog.dismiss();});
       page.getByLabel("Show warning notification").click();
       page.onDialog(dialog->
       {
           System.out.println(dialog.type());
           System.out.print(dialog.defaultValue());
       });

        b.close();
        playwright.close();

    }
}




