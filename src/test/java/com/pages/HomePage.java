package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import com.parameters.PropertyReader;

public class HomePage extends BasePage {
	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
	}
	//Property Reader
	PropertyReader propreader=new PropertyReader();
	By usbtn=By.className(propreader.getProperty("usbtn"));
	By menubtn=By.xpath(propreader.getProperty("menubtn"));
	By brandsbtn=By.xpath(propreader.getProperty("brandsbtn"));
	By hpbtn=By.linkText(propreader.getProperty("hpbtn"));
	By lenovobtn=By.linkText(propreader.getProperty("lenovobtn"));
	By dellbtn=By.xpath(propreader.getProperty("dellbtn"));
	//Method to click on menu button
	public void menuclick() {
		waitUntilElementToBeClickable(driver.findElement(menubtn));
		driver.findElement(menubtn)	.click();
		}
	//Method to click on brands button
	public void brandsclick() {
		WebElement brandsbtn1=driver.findElement(brandsbtn);
		waitUntilElementToBeClickable(brandsbtn1);
		brandsbtn1.click();
	}
	//Method to click on HP brand link
	public void hpclick() {
		WebElement hpbtn1=driver.findElement(hpbtn);
		waitUntilElementToBeClickable(hpbtn1);
		hpbtn1.click();
	}
	//Method to click on US link
	public void usclick() {
		WebElement usbtn1=driver.findElement(usbtn);
		waitUntilElementToBeClickable(usbtn1);
		usbtn1.click();
	}
	//Method to click on Lenovo brand link
	public void lenovoclick() {
		WebElement lenovobtn1=driver.findElement(lenovobtn);
		waitUntilElementToBeClickable(lenovobtn1);
		lenovobtn1.click();
	}
	//Method to click on Dell brand link
	public void dellclick() {
		WebElement dellbtn1=driver.findElement(dellbtn);
		waitUntilElementToBeClickable(dellbtn1);
		jsClick(dellbtn1);
	}
}
