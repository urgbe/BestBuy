package com.pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js=(JavascriptExecutor) driver;
	public BasePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		this.js=(JavascriptExecutor) driver;
	}
	public void getURL(String url) {
		driver.get(url);
	}
	//wait for element until it is clickable
	public void waitUntilElementToBeClickable(WebElement element) {
		wait=new WebDriverWait(driver,Duration.ofSeconds(12));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	//wait for element until it is visible
	public void waitUntilVisibilityOfElement(WebElement element) {
		wait=new WebDriverWait(driver,Duration.ofSeconds(12));
		wait.until(ExpectedConditions.visibilityOf(element)); 
	}
	//Javascript executor method for click
	public void jsClick(WebElement element) {
        try {
            js.executeScript("arguments[0].click();", element);
        } catch (JavascriptException e) {
            element.click();
        }
    }
	//Javascript executor method for scroll
	public void scroll() {
		js.executeScript("window.scrollBy(0, 1200);");
	}
	public void scroll1() {
		js.executeScript("window.scrollBy(0, 200);");
	}
}
