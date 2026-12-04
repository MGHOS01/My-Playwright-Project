package com.madhurima.stepDefinitions;

import com.madhurima.PageObjectFolder.HomePage;
import com.madhurima.factory.PlaywrightFactory;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.*;

public class HomePageSteps {

    Page page;
    PlaywrightFactory playwrightFactory;

    public HomePageSteps(PlaywrightFactory playwrightFactory)

    {
        this.playwrightFactory = playwrightFactory;
       // this.page = playwrightFactory.getPage();
    }




    @When("user clicks on Login Button")
    public void userClickLogin1()

    {   this.page = playwrightFactory.getPage();
        HomePage homePage= new HomePage(page);

        homePage.loginClick();

    }
    @When("the user should land on login Page")
    public void checkForCorrectPage()

    {
        System.out.println("Thread ID: " + Thread.currentThread().getId());
        this.page = playwrightFactory.getPage();
        HomePage homePage= new HomePage(page);

        homePage.checkCorrectPage();

    }
}
