package com.real.qa.base;


import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class Login {
	public static  WebDriver driver;
	
	
	public static void initialization() {
		///System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");
		//driver= new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	public static void tearDown() {
		driver.quit();
	}

}
