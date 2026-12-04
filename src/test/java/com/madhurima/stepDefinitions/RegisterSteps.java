package com.madhurima.stepDefinitions;


import com.madhurima.PageObjectFolder.RegisterPage;
import com.madhurima.factory.PlaywrightFactory;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterSteps {

    Page page;
    PlaywrightFactory playwrightFactory;
    RegisterPage registerPage;

    public RegisterSteps(PlaywrightFactory playwrightFactory)

    {
        this.playwrightFactory = playwrightFactory;
        this.page = playwrightFactory.getPage();
        registerPage= new RegisterPage(page);
    }




    @When("the user clicks on {string}")
    public void userEnterData1(String Data)

    { System.out.println("Thread ID: " + Thread.currentThread().getId());

        registerPage.clicksOrEnter(Data);




    }

    @Then("the user selects the radio-button {string}")
            public void click1(String elementName)
    {

        registerPage.click1(elementName);

    }
    @Then ("the user selects the Country")
            public void dropDown()
    {
        registerPage.dropDownSelections();
    }

    @Then ("the user check the checkbox {string}")

    public void messagevalidation(String element)
    {
        registerPage.checkBox(element);
    }



}
