package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class Dellbasepage extends BasePage{
	public Dellbasepage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
	}
	@FindBy(linkText="Dell Desktops") WebElement delldesktoplink;
	@FindBy(linkText="Alienware Gaming Laptops") WebElement dellgaminglaptoplink;
	//Method to click on dell desktops link
	public void delldesktopclick() {
		waitUntilVisibilityOfElement(delldesktoplink);
		 waitUntilElementToBeClickable(delldesktoplink);
		 jsClick(delldesktoplink);
	}
	//Method to click on dell gaming laptops link
	public void dellgaminglaptopclick() {
		waitUntilVisibilityOfElement(dellgaminglaptoplink);
		 waitUntilElementToBeClickable(dellgaminglaptoplink);
		 jsClick(dellgaminglaptoplink);
	}
}
