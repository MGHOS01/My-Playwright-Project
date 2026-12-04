package com.madhurima.PageObjectFolder;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

import java.util.HashMap;
import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class RegisterPage
{
   private Page page;
   Locator locator;


   public RegisterPage(Page page) {
      this.page = page;


   }

   public void clicksOrEnter(String Data) {


      if (Data.contains("register-link"))

         page.getByTestId("goto-register").click();

      else if (Data.contains("full-name"))
         page.getByTestId("fullname-input").fill("madhurima");
      else if (Data.contains("email"))
         page.getByTestId("email-input").fill("madhurima");
      else if (Data.contains("phone"))
         page.getByTestId("phone-input").fill("123456");
      else if (Data.contains("reg-username"))
         page.getByTestId("reg-username-input").fill("madhurima");
      else if (Data.contains("reg-password"))
         page.getByTestId("reg-password-input").fill("madhurima");

      else if (Data.contains("confirm-password"))
         page.getByTestId("confirm-password-input").fill("madhurima");
      else if (Data.contains("register-submit"))
         page.getByTestId("register-submit").click();


   }


   public void check() {
      page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Remember me")).click();

   }

   public void click1(String elementName) {


    //  locator = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(elementName));
     page.getByTestId("gender-male").check();
     // locator.check();
   }


   public void dropDownSelections() {
      page.getByTestId("country-select").selectOption("in");
      // page.getByTestId("country-select").selectOption( new SelectOption().setLabel("India"));


   }

   public void checkBox(String element)
   {
      page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(element));
   }
}




