package com.Final_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {

	public static WebDriver driver;   //null
	
	public static WebDriver broswer_Launch(String url) {
	driver=new ChromeDriver(); //local varaible
    driver.get(url);
    driver.manage().window().maximize();
    return driver;
	}
	
	public static void navigate_To(String url) {
    driver.navigate().to(url);
	}
	
	public static void input(WebElement element, String input) {
    element.sendKeys(input);
	}
	
	public static void click(WebElement element) {
    element.click();
	}

	public static void dropdown(WebElement element,String method,String value, int index) {
    Select s=new Select(element);
    if (method.equals("value")) {
		s.selectByValue(value);
	}else if (method.equals("text")) {
		s.selectByVisibleText(value);
	}else {
		s.selectByIndex(index);
	}
	}
	
}
