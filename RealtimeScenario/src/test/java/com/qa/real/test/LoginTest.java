package com.qa.real.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.real.qa.base.Login;
import com.real.qa.page.Loginpage;

public class LoginTest extends Login{
	Loginpage loginpage;
	
	@BeforeClass
	public void setup() {
		initialization();
		loginpage=new Loginpage(driver);
	}
	@Test
	public void verifyloginpage() {
		loginpage.enterusername("student");
		loginpage.enterpassword("Password123");
		loginpage.clicklogin();
	}

}
