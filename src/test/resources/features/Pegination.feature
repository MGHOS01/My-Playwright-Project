Feature: Dynamic Pagination Table, As a user
  I want to interact with the dynamic pagination table
  So that I can search, navigate and validate product records


  # --------------------------------------------------
  # 1. INITIAL TABLE VALIDATION
  # --------------------------------------------------

  @SmokeTest @Pagination1
  Scenario: Verify dynamic pagination table loads successfully
    Given user navigates to the dynamic pagination table
    Then the page title should be Dynamic Pagination Table
    And the table should display 5 data rows
    And the pagination controls should be visible
    And the rows per page dropdown should be visible
    And the search field should be visible


  @Pagination
  Scenario: Verify default pagination state
    Given user navigates to the dynamic pagination table
    Then page number "1" should be selected by default
    And the table should display records from "1" to "5" of "50"


  # --------------------------------------------------
  # 2. PAGE NAVIGATION
  # --------------------------------------------------

  @Pagination
  Scenario: Navigate to the next page
    Given user navigates to the dynamic pagination table
    When user clicks on the Next button
    Then page number "2" should be selected
    And the table should display records from "6" to "10" of "50"


  @Pagination
  Scenario: Navigate to a specific page
    Given user navigates to the dynamic pagination table
    When user clicks on page number "4"
    Then page number "4" should be selected
    And the table should display records from "16" to "20" of "50"


  @Pagination
  Scenario: Navigate to the last page
    Given user navigates to the dynamic pagination table
    When user clicks on page number "10"
    Then page number "10" should be selected
    And the table should display records from "46" to "50" of "50"


  @Pagination
  Scenario: Navigate to the previous page
    Given user navigates to the dynamic pagination table
    When user clicks on page number "4"
    And user clicks on the Previous button
    Then page number "3" should be selected
    And the table should display records from "11" to "15" of "50"


  @Pagination @Boundary
  Scenario: Verify Previous button is disabled on first page
    Given user navigates to the dynamic pagination table
    Then the Previous button should be disabled


  @Pagination @Boundary
  Scenario: Verify Next button is disabled on last page
    Given user navigates to the dynamic pagination table
    When user clicks on page number "10"
    Then the Next button should be disabled


  # --------------------------------------------------
  # 3. ROWS PER PAGE
  # --------------------------------------------------

  @Pagination
  Scenario Outline: Change the number of rows displayed per page
    Given user navigates to the dynamic pagination table
    When user selects "<rowCount>" rows per page
    Then the table should display "<expectedRows>" data rows
    And the total number of records should remain "50"

    Examples:
      | rowCount | expectedRows |
      | 5        | 5            |
      | 10       | 10           |
      | 25       | 25           |
      | 50       | 50           |


  @Pagination
  Scenario: Verify pagination recalculates after changing page size
    Given user navigates to the dynamic pagination table
    When user selects "10" rows per page
    Then the pagination should display "5" pages


  # --------------------------------------------------
  # 4. SEARCH FUNCTIONALITY
  # --------------------------------------------------

  @Search
  Scenario: Search for an existing product
    Given user navigates to the dynamic pagination table
    When user searches for "Pen Holder"
    Then the table should display the product "Pen Holder"
    And all displayed rows should match the search criteria


  @Search
  Scenario: Search using partial product name
    Given user navigates to the dynamic pagination table
    When user searches for "Laptop"
    Then the table should display matching products


  @Search
  Scenario: Search for a nonexistent product
    Given user navigates to the dynamic pagination table
    When user searches for "NonExistingProduct123"
    Then no matching product records should be displayed


  @Search
  Scenario: Clear the search field
    Given user navigates to the dynamic pagination table
    When user searches for "Pen Holder"
    And user clears the search field
    Then the complete product dataset should be displayed


  @Search
  Scenario: Search using uppercase product name
    Given user navigates to the dynamic pagination table
    When user searches for "PEN HOLDER"
    Then the table should display the matching product


  @Search
  Scenario: Search using leading and trailing spaces
    Given user navigates to the dynamic pagination table
    When user searches for "  Pen Holder  "
    Then the table should display the matching product


  # --------------------------------------------------
  # 5. SEARCH AND PAGINATION COMBINATIONS
  # --------------------------------------------------

  @Search @Pagination
  Scenario: Search for a product after navigating to another page
    Given user navigates to the dynamic pagination table
    When user clicks on page number "4"
    And user searches for "Pen Holder"
    Then the matching product should be displayed


  @Search @Pagination
  Scenario: Verify pagination after applying search
    Given user navigates to the dynamic pagination table
    When user searches for "Office"
    Then the pagination should reflect the filtered results


  @Search @Pagination
  Scenario: Change page size after applying search
    Given user navigates to the dynamic pagination table
    When user searches for "Office"
    And user selects "10" rows per page
    Then the filtered results should display up to "10" rows per page


  # --------------------------------------------------
  # 6. TABLE DATA VALIDATION
  # --------------------------------------------------

  @DataValidation
  Scenario: Verify table column headers
    Given user navigates to the dynamic pagination table
    Then the table should contain the following columns
      | ID       |
      | Product  |
      | Category |
      | Price    |
      | Stock    |
      | Rating   |


  @DataValidation
  Scenario: Verify product IDs are displayed in ascending order
    Given user navigates to the dynamic pagination table
    When user retrieves all product IDs from the current page
    Then the product IDs should be in ascending order


  @DataValidation
  Scenario: Verify product details for a specific ID
    Given user navigates to the dynamic pagination table
    When user searches for product ID "16"
    Then the product details should be:
      | ID      | 16         |
      | Product | Pen Holder |
      | Category| Office     |
      | Price   | $8.99      |
      | Stock   | 410        |
      | Rating  | 3.8        |


  @DataValidation
  Scenario: Verify all displayed rows contain complete data
    Given user navigates to the dynamic pagination table
    Then every displayed product row should contain all 6 columns


  @DataValidation
  Scenario: Verify product prices are in valid numeric format
    Given user navigates to the dynamic pagination table
    Then all displayed product prices should be valid numeric values


  @DataValidation
  Scenario: Verify stock values are non-negative
    Given user navigates to the dynamic pagination table
    Then all displayed stock values should be greater than or equal to zero


  @DataValidation
  Scenario: Verify product ratings are within the valid range
    Given user navigates to the dynamic pagination table
    Then all displayed ratings should be between 0 and 5


  # --------------------------------------------------
  # 7. COMBINED SCENARIOS
  # --------------------------------------------------

  @Regression
  Scenario: Navigate pages and validate product IDs
    Given user navigates to the dynamic pagination table
    When user clicks on page number "4"
    Then the displayed product IDs should be:
      | 16 |
      | 17 |
      | 18 |
      | 19 |
      | 20 |
    When user clicks on page number "5"
    Then the displayed product IDs should be:
      | 21 |
      | 22 |
      | 23 |
      | 24 |
      | 25 |


  @Regression
  Scenario: Verify complete pagination workflow
    Given user navigates to the dynamic pagination table
    When user selects "10" rows per page
    And user navigates to page number "3"
    And user searches for "Office"
    Then the displayed results should match the search criteria
    And the displayed row count should not exceed "10"
