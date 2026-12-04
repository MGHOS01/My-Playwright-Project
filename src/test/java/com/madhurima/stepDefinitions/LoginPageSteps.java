package com.madhurima.stepDefinitions;

import com.madhurima.PageObjectFolder.LoginPage;
import com.madhurima.factory.PlaywrightFactory;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.*;

import Utility.TestContext;

public class LoginPageSteps {

    Page page;
    PlaywrightFactory playwrightFactory;
    LoginPage loginPage;
    TestContext testContext;

    public LoginPageSteps(PlaywrightFactory playwrightFactory, TestContext testContext)

    {
        this.playwrightFactory = playwrightFactory;
        this.page = playwrightFactory.getPage();
        this.testContext = testContext;
         loginPage= new LoginPage(page);

    }




    @When("user enters data {string}")
    public void userEnterData(String Data)

    {
        System.out.println("Thread ID: " + Thread.currentThread().getId());
        String dataValue =
            testContext.getTestData().get(Data);

        loginPage.userEnterData(dataValue);
        //page.waitForTimeout(10000);



    }

    @Then("the user click on {string}")
            public void click(String elementName)
    {
       // this.page= playwrightFactory.getPage();
       // LoginPage loginPage= new LoginPage(page);
        loginPage.click1(elementName);

    }
    @Then ("user validates the status message {string} successfully")
            public void messagevalidation(String elementName)
    {
        String dataValue =
                testContext.getTestData().get(elementName);
        loginPage.messegeValidation(dataValue);
    }


}
