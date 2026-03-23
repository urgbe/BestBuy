package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import org.testng.Assert;


public class Cartpage extends BasePage{

	public Cartpage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
	}
	@FindBy(xpath="//a[contains(.,'Dell - Slim Desktop - Intel Core Ultra 7 265 2025 - 16GB Memory - 1TB Storage - Black')]") WebElement dellproduct;
	@FindBy(xpath="//button[@class='c-button-link cart-item__remove']") WebElement removebtn;
	@FindBy(xpath="//div[@class='removed-item-info__message']") WebElement removemessage;
	//Method to verify is element added to cart
	public void verifyproductaddedtocart() {
		String title = driver.getTitle();
		Assert.assertTrue(dellproduct.getText().contains("Dell - Slim Desktop - Intel Core Ultra 7 265 2025 - 16GB Memory - 1TB Storage - Black"),"Expected to added to the cart");
	}
	//Method to click on remove button
	public void removeclick() {
		waitUntilVisibilityOfElement(removebtn);
		waitUntilElementToBeClickable(removebtn);
		jsClick(removebtn);
	}
	//Method to verify is element removed from cart
	public String getcartremovemessage() {
		return removemessage.getText();
	}
	public void verifyproductremovedfromcart() {
		Assert.assertTrue(getcartremovemessage().contains("We’ve removed this item from your cart."), "Mismatched");
	}
}
