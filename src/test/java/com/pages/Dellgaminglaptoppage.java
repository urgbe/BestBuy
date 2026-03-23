package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

public class Dellgaminglaptoppage extends BasePage{

	public Dellgaminglaptoppage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
	}
	@FindBy(xpath="//input[@placeholder='Min Price']") WebElement minrange;
	@FindBy(xpath="//input[@placeholder='Max Price']") WebElement maxrange;
	@FindBy(xpath="//button[@class='relative border-xs border-solid rounded-lg justify-center items-center self-start flex flex-col cursor-pointer px-200 py-100 border-comp-outline-default-muted bg-comp-surface-default current-price-facet-set-button']") WebElement setbtn;
	@FindBy(xpath="//div[@class='no-results-with-reset']") WebElement errormessage;
	//Method to set minimun and maximum price range to the products
	public void pricerange(String minrangeinput,String maxrangeinput) {
		waitUntilVisibilityOfElement(minrange);
		waitUntilVisibilityOfElement(maxrange);
		minrange.sendKeys(minrangeinput);
		maxrange.sendKeys(maxrangeinput);
	}
	//Method to click on set button
	public void settnclick() {
		waitUntilElementToBeClickable(setbtn);
		setbtn.click();
		driver.navigate().refresh();
	}
	//Method to verify invalid input for price range
	public void verifyerrormessage() {
		Assert.assertTrue(errormessage.getText().contains("No products found"),"Expected to display error message");
	}
}
