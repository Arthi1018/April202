package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Search_Hotel {
	
	@FindBy(id = "location")
	private WebElement location;

	public Search_Hotel(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLocation() {
		return location;
	}
	

}
