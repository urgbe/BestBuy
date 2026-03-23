Feature:Validate Best By application brands module
Background:
Given User is on the home page of the Best Buy application
When User click on menu
When User click on brands option
@TC1
Scenario:Validate Navigation from brands page to HP Monitors page
Given User is brands option for Hp brand
When click on HP brand option
And click on US country option
And click on HP monitors
Then It should be on HP monitors page successfully
@TC2
Scenario:Validate Exchange & return policy link is working properly for lenovo laptop
Given User is on brands option for lenovo brand
When click on lenovo brand option
And click on US country option
And click on lenovo laptops
And click on lenovo laptop product
And click on exchange and return policy link
Then It should navigate to its exchange and return policy page
@TC3
Scenario:Validdate add to cart functionality is working properly for dell desktop
Given User is on brands option for dell brand
When click on dell brand option
And click on US country option
And click on dell desktops
And click on dell desktop product
And click on add to cart button
And click on go to cart button
Then dell product should be added the cart
@TC4
Scenario:Validate remove from cart functionality is working properly for lenovo laptop
Given User is on brand option for lenovo brand
When click on lenovo brand option
And click on US country option
And click on lenovo gaming laptops
And click on lenovo gaming laptop product
And click on add to cart button for lenovo
And click on go to cart button lenovo
And click on remove button
Then lenovo product should be removed from the cart
@TC5
Scenario:Validate user sets invalid min and maxprice range and no product displays
Given User is on brand option for dell brand
When click on dell brand option
And click on US country option
And click on dell gaming laptops
And enter invalid min and max price range
|excelfile.xlsx|
And click on set button
Then error message will be displayed
@TC6
Scenario Outline:Validate feature selection is working properly for HP laptops
Given User is brand option for Hp brand
When click on HP brand option
And click on US country option
And click on hp laptops
And User enters the <sheetno> and <rowno>
Then desired features products should be displayed <sheetno> and <rowno>
Examples:
|sheetno|rowno|
|1|1|
|1|2|
|1|3|