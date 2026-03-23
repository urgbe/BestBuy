package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

public class Lenovolaptoppage extends BasePage{
	public Lenovolaptoppage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//a[contains(.,' - Yoga 7i 2-in-1 16\" 2K Touchscreen Laptop - Intel Core Ultra 7 155U 2023 - 16GB Memory - 1TB SSD - Storm Grey')]") WebElement lenovolaptoplink;
	@FindBy(xpath="//a[contains(.,'Return & Exchange Policy')]") WebElement returnbtn;
	@FindBy(xpath="//a[contains(.,' - LOQ 15.6\" Full HD Gaming Laptop - AMD Ryzen 5 7235HS - 16GB Memory - NVIDIA GeForce RTX 4050 - 512GB SSD - Luna Grey')]") WebElement lenovogaminglaptoplink;
	@FindBy(xpath="//button[@data-test-id='add-to-cart']") WebElement addtocartbtn;
	@FindBy(xpath="//a[@href='/cart']") WebElement gotocartbtn;
	//Method to click on Lenovo laptop product link
	public void lenovoproductclick() {
		waitUntilVisibilityOfElement(lenovolaptoplink);
		 waitUntilElementToBeClickable(lenovolaptoplink);
		 jsClick(lenovolaptoplink);
	}
	//Method to click on Lenovo laptop Exchange & return link
	public void returnclick() {
		waitUntilVisibilityOfElement(returnbtn);
		 waitUntilElementToBeClickable(returnbtn);
		 jsClick(returnbtn);
	}
	//Method to verify Exchange & return link is working
	public void verifyreturnpolicypage() {
		Assert.assertTrue(driver.getCurrentUrl().contains("return-exchange-policy"),"Expected to navigate to Exchange & Return Policy page");
	}
	//Method to click on Lenovo gaming laptop product
	public void lenovogamingproductclick() {
		waitUntilVisibilityOfElement(lenovogaminglaptoplink);
		 waitUntilElementToBeClickable(lenovogaminglaptoplink);
		 jsClick(lenovogaminglaptoplink);
	}
	//Method to click on add to cart button
	public void addtocartclick() {
		 try {
				Thread.sleep(2000);
			 } catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }		 scroll();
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
