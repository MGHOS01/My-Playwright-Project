package com.madhurima.Practice;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class DropDown
{
    public static void main(String[] args)
    {
        Playwright playwright = Playwright.create();
        Browser b = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext bc = b.newContext();
        Page page = bc.newPage();

        page.navigate("https://practice.rcvacademy.com/lists-dropdowns");

        //selectoptions
        page.getByTestId("color-select").selectOption("Green");


        //keyboardaction+combobox
        Locator dropDown= page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Select a vehicle"));
        dropDown.click();
        while(!dropDown.inputValue().equals("suv"))
        {
            page.keyboard().press("ArrowDown");
            page.waitForTimeout(500);
            page.keyboard().press("Enter");
            page.waitForTimeout(500);


        }
        System.out.print(dropDown.inputValue());
        page.waitForTimeout(1000);

        //ariarole.option for non native dropdowns
        Locator locator= page.getByRole(AriaRole.LISTBOX, new Page.GetByRoleOptions().setName("Fruit List"));
        locator.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Apricot")).click();
        page.waitForTimeout(2000);




        b.close();
playwright.close();

    }
}




