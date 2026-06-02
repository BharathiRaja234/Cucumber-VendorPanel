package com.Pom_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_Class {
	
		WebDriver driver;

		public Pom_Class(WebDriver driver1) {
			
			this.driver = driver1;
			PageFactory.initElements(driver1, this);	

		}
		
		//Login
		@FindBy(xpath="//input[@type='email']")
		public WebElement emailid;

		public WebDriver getDriver() {
			return driver;
		}

		public void setDriver(WebDriver driver) {
			this.driver = driver;
		}

		public WebElement getEmailid() {
			return emailid;
		}

		public void setEmailid(WebElement emailid) {
			this.emailid = emailid;
		}
		
		@FindBy(xpath="//input[@type='password']")
		public WebElement password;

		public WebElement getPassword() {
			return password;
		}

		public void setPassword(WebElement password) {
			this.password = password;
		}
		@FindBy(xpath="//button[text()='Login']")
		public WebElement loginbtn;

		public WebElement getLoginbtn() {
			return loginbtn;
		}

		public void setLoginbtn(WebElement loginbtn) {
			this.loginbtn = loginbtn;
		}
		
		
		
		
}


