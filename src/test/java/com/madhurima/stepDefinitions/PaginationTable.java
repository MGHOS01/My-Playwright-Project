package com.madhurima.stepDefinitions;


import Utility.TestContext;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.When;
import com.madhurima.PageObjectFolder.PaginationTablePage;
import com.madhurima.factory.PlaywrightFactory;



public class PaginationTable
{

    Page page;
    PlaywrightFactory playwrightFactory;
    PaginationTablePage paginationTable;
    TestContext testContext;



    public PaginationTable(PlaywrightFactory playwrightFactory, TestContext testContext)

    {
        this.playwrightFactory = playwrightFactory;
        this.page = playwrightFactory.getPage();
        this.testContext= testContext;
        paginationTable= new PaginationTablePage(page);

    }
    public String GetTestData(String testData)
    {
        String dataValue=GetTestData(testData);
        return dataValue;
    }




    @When("user navigates to the dynamic pagination table")
    public void navigateToDynamicPagination( )

    {

        paginationTable.navigateToDynamicPagination();

    }

    @When("the page title should be Dynamic Pagination Table")
    public void pageTitleValidation( )

    {

        paginationTable.pageTitleValidation();

    }

    @When("the table should display 5 data rows")
    public void countOfRows( )

    {

        paginationTable.countOfRows();

    }
    @When("the rows per page dropdown should be visible")
    public void rowsPerPageDropdown( )

    {

        paginationTable.rowsPerPageDropdown();

    }
    @When("the pagination controls should be visible")
    public void paginationControlVisibility( )

    {

        paginationTable.paginationControlVisibility();

    }
    @When("the search field should be visible")
    public void searchField( )

    {

        paginationTable.searchField();

    }

    @When("page number {string} should be selected by default")
    public void defaultField(String rowNumber )

    {
        String dataValue=GetTestData(rowNumber);
        paginationTable.defaultField(dataValue);

    }

    @When("the table should display records text {string} properly")
    public void displayDeafult(String text)

    {
        String dataValue=GetTestData(text);
        paginationTable.displayDeafult(dataValue);

    }

    @When("user clicks on {string}")
    public void clickButton(String button1)

    {

        paginationTable.clickButton(button1);

    }

//    @When("page number {string} should be selected")
//    public void displayDeafult( )
//
//    {
//
//        paginationTable.displayDeafult();
//
//    }

//    @When("the \"button\" button should be disabled")
//    public void displayDeafult( )
//
//    {
//
//        paginationTable.displayDeafult();
//
//    }






}
