package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

import com.parameters.PropertyReader;

public class HPbasepage extends BasePage {
	public HPbasepage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
		// TODO Auto-generated constructor stub
	}
	PropertyReader propreader=new PropertyReader();
	By hpmonitorbtn=By.linkText(propreader.getProperty("hpmonitorbtn"));
	@FindBy(linkText="HP laptops") WebElement hplaptopsbtn;
	//Method to click on HP monitors link
	public void hpmonitorclick() {
		WebElement monitorbtn1=driver.findElement(hpmonitorbtn);
		waitUntilVisibilityOfElement(monitorbtn1);
		waitUntilElementToBeClickable(monitorbtn1);
		monitorbtn1.click();
	}
	//Method to click on HP laptops link
	public void hplaptopclick() {
		waitUntilVisibilityOfElement(hplaptopsbtn);
		waitUntilElementToBeClickable(hplaptopsbtn);
		hplaptopsbtn.click();
	}
	//Method to verify if HP monitor page is opening
	public void verifyhpmonitorpage() {
		Assert.assertTrue(driver.getCurrentUrl().contains("hp-monitors"),"Expected to navigate to HP monitors page");
	}
}
