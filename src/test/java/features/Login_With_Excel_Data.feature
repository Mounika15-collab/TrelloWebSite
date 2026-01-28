Feature: Login Functionality
  @loginWithExcelData
  Scenario Outline: Login using Excel sheet data
    Given the user is on homepage
    When the user logs in from given sheetname "<SheetName>" and rownumber <RowNumber>
    And clicks on login button
    Then the user should redirected to homepage <RowNumber>

    Examples:
    |SheetName|RowNumber|
    |LoginDetails|0     |
    |LoginDetails|1     |
