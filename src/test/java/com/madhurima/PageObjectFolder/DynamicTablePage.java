package com.madhurima.PageObjectFolder;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.cucumber.datatable.DataTable;


import java.util.List;
import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import static org.testng.Assert.*;


public class DynamicTablePage {
   private Page page;
   Locator locator;


   public DynamicTablePage(Page page) {
      this.page = page;


   }

   public void clickOnDynamicTable() {


      page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Dynamic Table")).click();


   }

   public void assertionCheck(String elementName) {


      Locator locator = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(elementName));
      assertThat(locator).equals(elementName);
      assertEquals(locator.innerText(),"elementName");


   }

   public void rowCountCheck(String elementName) {


      page.getByTestId("Rows: " + elementName);
   }

   public void enterNameInSearchBox(String elementName) {


      page.getByTestId("table-search").fill(elementName);
   }

   public void nameAssertion(String elementName) {


      assertThat(page.getByRole(AriaRole.TABLE, new Page.GetByRoleOptions().setName(elementName))).equals(elementName);
   }

   public void clicksPencilIcon() {


      page.locator("//*[@class='fas fa-pencil-alt']").click();
   }

   public void deleteName() {


      Locator locator = page.locator("//*[@value='Alice Johnson']");
      locator.dblclick();
      page.keyboard().press("Backspace");

      page.waitForTimeout(3000);
   }

   public void saveNewData() {


      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save row 1")).click();
   }

   public void nameVisible(String elementName) {


      Locator l = page.getByRole(AriaRole.TABLE, new Page.GetByRoleOptions().setName("Dynamic employee table")).getByText(elementName);
      assertThat(l).hasText(elementName);
      assertEquals(l.innerText(),elementName);

      page.waitForTimeout(3000);
   }


   public void findMatchBasedOnInput(String elementName) {


      Locator rows = page.locator("#dynamic-table-body tr");
      for (int i = 0; i < rows.count(); i++)
      {
         Locator row = rows.nth(i);
         String salary = row.locator("td").nth(3).innerText();

//         List<Locator> rows = page.locator("//tr[@data-row-id]").all();
//         for (Locator row : rows) {

//            String id = row.locator("[data-col='id']").innerText();
         int salaryModified = Integer.parseInt(salary.replace("$", "").replace(",", ""));
         if (salaryModified > 90000) {
            String name = row.locator("td").nth(1).innerText();
//            Locator row = page.locator("#dynamic-table tr")
//                    .filter(new Locator.FilterOptions()
//                            .setHasText("$95,000"));

            // String productId = row.locator("td").nth(1).innerText();

            System.out.println(name + " has salary " + salaryModified);


         }


      }


   }

   public void printAllDataSeleniumPractice() {

      System.out.println("Please find the list of all the data in 1st pattern with selenium concept");
      List<Locator> rows = page.locator("//tr[@data-row-id]").all();
      for (Locator row : rows) {


         String id = row.locator("[data-col='id']").innerText();
         String name = row.locator("[data-col='name']").innerText();
         String department = row.locator("[data-col='department']").innerText();
         String Salary = row.locator("[data-col='salary']").innerText();
         String status = row.locator("[data-col='status']").innerText();
         System.out.println(id + "|" + name + "|" + department + "|" + Salary + "|" + status);
      }


      System.out.println("Please find the list of all the data in 2nd pattern");
      List<String> employeeData = page.locator("[data-row-id]").allInnerTexts();
      for (String e : employeeData)

         System.out.println(e);


   }

   public void assertionConcept2() {
      assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(" Dynamic Table"))).isVisible();
   }

   public void checkName(String elementName) {
      Locator rows = page.locator("#dynamic-table-body > tr");
      //List<Locator> rows1 = page.locator("#dynamic-table-body > tr").all();
      for (int i = 0; i < rows.count(); i++) {
         Locator row = rows.nth(i);
         String name = row.locator("td").nth(1).innerText();
         System.out.println(name);
         if (name.contains(elementName)) {
            System.out.println("the salary of " + elementName + " is " + row.locator("td").nth(3).innerText());

         }
      }
   }

   public void addNewRow() {
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add a new row")).click();
   }

   public void changeAndSaveNewRow() {

      page.locator("//*[@data-row-id='6']/i[@class='fas fa-pencil-alt']").click();
      Locator locator = page.locator("//*[@data-row-id='6']/td[2]/input");
      locator.click();
      page.keyboard().press("Control+A");
      page.keyboard().press("Delete");

      //page.waitForTimeout(3000);


      page.keyboard().press("a");
      page.keyboard().press("b");


      page.locator("//*[@data-row-id=\"6\"]/i[@class='fas fa-check']").click();
      page.waitForTimeout(5000);
   }

   public void checkDataTable(DataTable data)
   {
      List<Map<String,String>> employees= data.asMaps();

      Locator rows = page.locator("#dynamic-table-body tr");
      int rowCount = rows.count();

         for (int i = 0; i < rowCount; i++) {
            Map<String, String> employee = employees.get(i);
            Locator row = rows.nth(i);
            assertTrue(row.locator("td").nth(0).innerText().equals(employee.get("ID")));
            System.out.println(row.locator("td").nth(0).innerText()+" and "+employee.get("ID"));
            assertTrue(row.locator("td").nth(1).innerText().equals(employee.get("Name")));
            System.out.println(row.locator("td").nth(1).innerText()+" and "+employee.get("Name"));
            assertTrue(row.locator("td").nth(2).innerText().equals(employee.get("Department")));
            System.out.println(row.locator("td").nth(2).innerText()+" and "+employee.get("Department"));
            assertTrue(row.locator("td").nth(3).innerText().equals(employee.get("Salary")));
            System.out.println(row.locator("td").nth(3).innerText()+" and "+employee.get("Salary"));
            assertTrue(row.locator("td").nth(4).innerText().equals(employee.get("Status")));
            System.out.println(row.locator("td").nth(4).innerText()+" and "+employee.get("Status"));


         }

   }
}




