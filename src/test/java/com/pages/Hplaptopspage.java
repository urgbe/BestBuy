package com.pages;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;

public class Hplaptopspage extends BasePage{

	public Hplaptopspage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
		// TODO Auto-generated constructor stub
	}
	@FindBy(id="features_facet-search-bar-input") WebElement featureinput;
	@FindBy(xpath="//button[@class='quick-filter-item quick-filter-visibility selected']") WebElement category;
	//Method to click on input button to input features
	public void input(String input) {
		 waitUntilVisibilityOfElement(featureinput);
		 featureinput.sendKeys(input);
		 driver.findElement(By.linkText(input)).click();
		 driver.navigate().refresh();
		 try {
				Thread.sleep(2000);
			 } catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }		 scroll1();
		 }
	//Method to verify features are applied to products
	public void verifyfeaturesapplid(String input) {
	      Assert.assertTrue(category.getText().contains(input),"Expected to select desired feature");
	}
		
}
