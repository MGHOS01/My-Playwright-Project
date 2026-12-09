package com.madhurima.PageObjectFolder;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.cucumber.java.it.Data;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class LoginPage {
   private final Page page;
   Locator locator;
   //private Locator loginButton;

   public LoginPage(Page page) {
      this.page = page;


   }

   public void userEnterData(String Data) {

      if (Data.contains("admin")) {
         page.getByRole(AriaRole.TEXTBOX, new
                 Page.GetByRoleOptions().setName("Username")).fill(Data);
      } else if (Data.contains("password")) {
         page.getByRole(AriaRole.TEXTBOX, new
                 Page.GetByRoleOptions().setName("Password")).fill(Data);
      }
   }




   public void check() {
      page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Remember me")).click();
      // page.waitForTimeout(10000);
   }

   public void click1(String elementName) {

      if (elementName.contains("Remember")) {
         locator = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(elementName));
         locator.click();
      }
      //page.waitForTimeout(10000);

      else if (elementName.contains("Sign"))

         page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(elementName)).click();

      else if (elementName.contains("Register"))

         page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(elementName)).click();
   }

   public void messegeValidation(String elementName)

   {
      assertThat(page.getByText(elementName)).isVisible();

   }
}




