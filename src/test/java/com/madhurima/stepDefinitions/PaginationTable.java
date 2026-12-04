package com.madhurima.stepDefinitions;


import com.microsoft.playwright.Page;
import io.cucumber.java.en.When;
import com.madhurima.PageObjectFolder.PaginationTablePage;
import com.madhurima.factory.PlaywrightFactory;

public class PaginationTable
{

    Page page;
    PlaywrightFactory playwrightFactory;
    PaginationTablePage paginationTable;

    public PaginationTable(PlaywrightFactory playwrightFactory)

    {
        this.playwrightFactory = playwrightFactory;
        this.page = playwrightFactory.getPage();
        paginationTable= new PaginationTablePage(page);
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




}
