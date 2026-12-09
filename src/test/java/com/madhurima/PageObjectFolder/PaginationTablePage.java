package com.madhurima.PageObjectFolder;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import org.testng.Assert;
import org.testng.asserts.*;

public class PaginationTablePage
{
    private final Page page;

    public PaginationTablePage(Page page)
    {
        this.page= page;

    }

    public void navigateToDynamicPagination()
    {
        page.getByText("Pagination Table").nth(1).click();
    }

    public void pageTitleValidation()
    {
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(" Dynamic Pagination Table")).isVisible();
    }

    public void rowsPerPageDropdown()
      {
        page.getByTestId("page-size").locator("option[value='5']").isVisible();

        }

    public void countOfRows()
   {

//---learn code--
//        System.out.println("Visible rows: " +
//                rows.locator(":visible").count());
//
//        System.out.println("First row visible: " +
//                rows.first().isVisible());

        Locator rows=page.locator("[data-testid='pagination-row']");
        int count= rows.count();
        Assert.assertEquals(5, count);

    }

    public void paginationControlVisibility()
    {
       Locator rows= page.locator(".page-btn");
        int count= rows.count();
        Assert.assertEquals(12, count);




    }


    public void searchField()
    {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search pagination table")).isVisible();

    }

    public void defaultField(String dataValue)
    {
       String color= page.getByTestId("pag-btn-"+dataValue).evaluate("el => getComputedStyle(el).backgroundColor")
            .toString();

        System.out.println("color is"+color);
    }
    public void displayDeafult(String text)
    {
        //page.getByText(text).isVisible();
        Assert.assertEquals(page.locator("input[placeholder='Search…']~span").innerText(),text);
    }
    public void clickButton(String button1)
    {
        page.locator("//*[contains(@aria-label,'" + button1 + "')]").click();
    }

}
