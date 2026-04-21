package com.Final_Project;

import org.openqa.selenium.WebDriver;

import com.pom.Login;
import com.pom.Search_Hotel;
public class Runner extends BaseClass{
	
	public static WebDriver driver= broswer_Launch("https://adactinhotelapp.com/");
	
	public static void main(String[] args) {
	
		
		Login l=new Login(driver);
		input(l.getUsername(), "Daniel00");
		input(l.getPassword(), "0987654321");
		click(l.getLogin());
		
		Search_Hotel s=new Search_Hotel(driver);
		dropdown(s.getLocation(), "text", "Sydney", 0);
		
	}


}
