package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class Delldesktoppage extends BasePage{
	@FindBy(xpath="//button[@data-test-id='add-to-cart']") WebElement addtocartbtn;
	@FindBy(xpath="//a[contains(.,' - Slim Desktop - Intel Core Ultra 7 265 2025 - 16GB Memory - 1TB Storage - Black')]") WebElement dellproduct;
	@FindBy(xpath="//a[@href='/cart']") WebElement gotocartbtn;
	public Delldesktoppage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
	}
	//Method to click  on dell desktops product link
	public void delldesktopclick() {
		waitUntilVisibilityOfElement(dellproduct);
		 waitUntilElementToBeClickable(dellproduct);
		 jsClick(dellproduct);
	}
	//Method to click on add to cart button
	public void addtocartclick() {
		waitUntilVisibilityOfElement(addtocartbtn);
		 waitUntilElementToBeClickable(addtocartbtn);
		 jsClick(addtocartbtn);
	}
	//Method to click on go to cart button
	public void gotocartclick() {
		waitUntilVisibilityOfElement(gotocartbtn);
		 waitUntilElementToBeClickable(gotocartbtn);
		 jsClick(gotocartbtn);
	}
}
