Feature: To Test DynamicTable  Functionality

  @DynamicTest
  Scenario: Testing the DynamicTable Functionality
    When user clicks on the Dynamic Table option
    Then the user should land on "Dynamic Table" Page
    Then user checks row count is "5"
    Given the user enters data "Alice" in the search box
    Then the name visible is "Alice Johnson"
    Then user checks row count is "1"
    Then the user clicks on Pencil icon
    Then the user deletes Alice johnson
    Then the user clicks on green tick mark
    Then the user checks the name visible "Alice"

  @DynamicTest
  Scenario: Testing the DynamicTable Functionality
    When user clicks on the Dynamic Table option
    Then the user should land on "Dynamic Table" Page
    Then user checks row count is "5"
    Then user extracts the name of the candidate where salary is greater than "$90,000"
    Then the user prints all the table data

  @DynamicTest
  Scenario: Testing the DynamicTable Functionality
    When user clicks on the Dynamic Table option
    Then the user should land on Dynamic Table Page
    Then user checks row count is "5"
    Then user extracts the salary where name is "David"

  @DynamicTest
  Scenario: Testing the DynamicTable Functionality
    When user clicks on the Dynamic Table option
    Then the user should land on Dynamic Table Page
    Then user checks row count is "5"
    Then user add a new row
    Then user changes the data in the new row
    Then user checks row count is "6"

  @DynamicTest1
  Scenario: Testing the DynamicTable Functionality
    When user clicks on the Dynamic Table option
    Then the user should land on Dynamic Table Page
    Then user checks row count is "5"
    Then user checks all the data against the Input table

 |ID | Name| Department| Salary | Status|
  |1	|Alice Johnson|	Engineering|	$95,000	|Active|

  |2 |	Bob Martinez|	Marketing|	$72,000   |	Active|

  |3 |	Carol White	|HR|	$68,000|	On Leave         |

  |4 |	David Lee     |	Engineering	|$105,000|	Active|

  |5 |	Eva Brown     |	Finance	    |$88,000	|Inactive|






