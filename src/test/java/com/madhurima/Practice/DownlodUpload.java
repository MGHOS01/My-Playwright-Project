package com.madhurima.Practice;

import com.microsoft.playwright.*;

import java.nio.file.Paths;

public class DownlodUpload
{
    public static void main(String[] args)
    {
        Playwright playwright = Playwright.create();
        Browser b = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext bc = b.newContext();
        Page page = bc.newPage();

       page.navigate("https://practice.rcvacademy.com/file-upload");
        page.locator("//*[@id='uploadFile']")
                .setInputFiles(Paths.get("C:\\Learning\\Automation testing\\form.pdf"));
        page.waitForTimeout(3000);
        page.navigate("https://practice.rcvacademy.com/file-download");
       Download download = page.waitForDownload(() ->
       {
          page.getByLabel("Download CSV file").click();
        });

        download.saveAs(Paths.get("C:\\Learning\\Automation testing\\data-export1.pdf"));



        b.close();
        playwright.close();

    }
}




