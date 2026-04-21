package com.stepdef;

import org.openqa.selenium.WebDriver;

import com.Final_Project.BaseClass;
import com.pom.Login;
import com.pom.Search_Hotel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class Step_Definition extends BaseClass{
	
	public static WebDriver driver=broswer_Launch("https://adactinhotelapp.com/");
	public static Login l=new Login(driver);
	public static Search_Hotel s=new Search_Hotel(driver);
	
	@Given("Browser should be launched")
	public void browser_should_be_launched() {
	    System.out.println("BROWSER HAS BEEN LAUNCHED");
	}
	
	@When("User enters the {string} in the username field")
	public void user_enters_the_in_the_username_field(String string) {
		input(l.getUsername(), string);
	}
	@When("User enters the {string} in the password field")
	public void user_enters_the_in_the_password_field(String string) {
		input(l.getPassword(), string);
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
	   click(l.getLogin());
	}
	@Then("User should get navigated to Search hotel page")
	public void user_should_get_navigated_to_search_hotel_page() {
	    String expected="Adactin.com - Search Hotel";
	    String actual = driver.getTitle();
	    Assert.assertEquals(expected, actual);
	}
	
	@When("User should select a location from the location dropdown")
	public void user_should_select_a_location_from_the_location_dropdown() {
	    dropdown(s.getLocation(), "text", "Sydney", 0);
	}





}
