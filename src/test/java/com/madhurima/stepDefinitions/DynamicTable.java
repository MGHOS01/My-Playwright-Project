package com.madhurima.stepDefinitions;



import com.madhurima.PageObjectFolder.DynamicTablePage;
import com.madhurima.factory.PlaywrightFactory;
import com.microsoft.playwright.Page;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class DynamicTable {

    Page page;
    PlaywrightFactory playwrightFactory;
    DynamicTablePage dynamicTable;

    public DynamicTable(PlaywrightFactory playwrightFactory)

    {
        this.playwrightFactory = playwrightFactory;
        this.page = playwrightFactory.getPage();
        dynamicTable= new DynamicTablePage(page);
    }




    @When("user clicks on the Dynamic Table option")
    public void clickOnDynamicTable( )

    {

        dynamicTable.clickOnDynamicTable();




    }

    @Then("the user should land on {string} Page")
            public void assertionCheck(String elementName)
    {

        dynamicTable.assertionCheck(elementName);

    }
    @Then("user checks row count is {string}")
    public void rowCountCheck(String elementName)
    {

        dynamicTable.rowCountCheck(elementName);

    }

    @Then("the user enters data {string} in the search box")
    public void enterNameInSearchBox(String elementName)
    {

        dynamicTable.enterNameInSearchBox(elementName);

    }

    @Then("the name visible is {string}")
    public void nameAssertion(String elementName)
    {

        dynamicTable.nameAssertion(elementName);

    }
    @Then("the user clicks on Pencil icon")
    public void clicksPencilIcon()
    {

        dynamicTable.clicksPencilIcon();

    }

    @Then("the user deletes Alice johnson")
    public void deleteName()
    {

        dynamicTable.deleteName();

    }
    @Then("the user clicks on green tick mark")
    public void saveNewData()
    {

        dynamicTable.saveNewData();

    }

    @Then("the user checks the name visible {string}")
    public void nameVisible(String elementName)
    {

        dynamicTable.nameVisible(elementName);

    }
    @Then("user extracts the name of the candidate where salary is greater than {string}")
    public void findMatchBasedOnInput(String elementName)
    {

        dynamicTable.findMatchBasedOnInput(elementName);

    }
    @Then("the user prints all the table data")
    public void printAllDataSeleniumPractice( )
    {

        dynamicTable.printAllDataSeleniumPractice();

    }
    @Then("the user should land on Dynamic Table Page")
    public void assertionConcept2( )
    {

        dynamicTable.assertionConcept2();

    }
    @Then("user extracts the salary where name is {string}")
    public void checkName(String elementName )
    {

        dynamicTable.checkName(elementName);

    }

    @Then("user add a new row")
    public void addNewRow()
    {

        dynamicTable.addNewRow();

    }
    @Then("user changes the data in the new row")
    public void changeAndSaveNewRow()
    {

        dynamicTable.changeAndSaveNewRow();

    }
    @Then("user checks all the data against the Input table")
    public void checkDataTable(DataTable data)

    {


        dynamicTable.checkDataTable(data);


    }


}
