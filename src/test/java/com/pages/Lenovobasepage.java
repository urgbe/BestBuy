package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class Lenovobasepage extends BasePage{
	public Lenovobasepage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
	}
	@FindBy(xpath="//a[contains(.,'Laptops')]") WebElement lenovolaptopslink;
	@FindBy(xpath="//a[contains(.,'Lenovo Legion ')]") WebElement lenovogaminglaptopslink;
	//Method to click on Lenovo laptop link
	public void clicklenovolaptop() {
		waitUntilVisibilityOfElement(lenovolaptopslink);
		 waitUntilElementToBeClickable(lenovolaptopslink);
		 jsClick(lenovolaptopslink);
	}
	//Method to click on Lenovo Gaming laptop link
	public void clicklenovogaminglaptop() {
		waitUntilVisibilityOfElement(lenovogaminglaptopslink);
		 waitUntilElementToBeClickable(lenovogaminglaptopslink);
		 jsClick(lenovogaminglaptopslink);
	}
}
