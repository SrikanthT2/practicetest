package com.real.qa.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	
	WebDriver driver;
	public By UsernameField=By.xpath("//input[@id='username']");
	public By passwordField=By.xpath("//input[@id='password']");
	public By login=By.xpath("//button[@id='submit']");
	
	
	public Loginpage(WebDriver driver) {
		this.driver=driver;
	}
	public void enterusername(String username) {
		driver.findElement(UsernameField).sendKeys(username);
	}
	public void enterpassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}
	public void clicklogin() {
		driver.findElement(login).click();
	}

}
