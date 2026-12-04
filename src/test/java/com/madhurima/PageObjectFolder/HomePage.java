package com.madhurima.PageObjectFolder;


import com.microsoft.playwright.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class HomePage
{
   private Page page;
   private Locator loginButton;

   public HomePage(Page page)
   {
      this.page= page;


   }

   public void loginClick()
   {
      this.loginButton= page.locator("a[data-label='Login Page'] i");
   loginButton.click();
   }
   public void checkCorrectPage()
   {
      assertThat(page.locator("//*[text()='Login Page']")).hasText("Login Page");
   }


}