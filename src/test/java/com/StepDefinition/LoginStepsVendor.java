package com.StepDefinition;

import java.io.IOException;

import com.Base_Class.Base_Class;
import com.Pom_Class.Pom_Class;

import Helper_Package.File_reader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepsVendor extends Base_Class{

	Pom_Class ap = new Pom_Class(driver);
	
	@When("user launches the application")
	public void user_launches_the_application() throws IOException {
String base_url = File_reader.getInstance().getInstanceAR().Base_url();
driver.get(base_url);
		
	
	}
	@When("user enters the {string}")
	public void user_enters_the(String string) throws InterruptedException {
		Thread.sleep(3000);
		ap.emailid.click();
	    ap.emailid.sendKeys(string);
	}
	@When("user entered the {string}")
	public void user_entered_the(String string) throws InterruptedException {
		Thread.sleep(3000);
		ap.password.click();
		ap.password.sendKeys(string);
}
	@Then("clicks the login button")
	public void clicks_the_login_button() throws InterruptedException {
		Thread.sleep(3000);
		ap.loginbtn.click();
	    
	}
	@When("user entered invalid {string}")
	public void user_entered_invalid(String string) throws InterruptedException {
		Thread.sleep(3000);
	    ap.emailid.click();
	    ap.emailid.sendKeys(string);
	}
	@When("user entered the valid {string}")
	public void user_entered_the_valid(String string) {
	   ap.password.click();
	   ap.password.sendKeys(string);
	}
	@Then("clicked the login button")
	public void clicked_the_login_button() {
	  ap.loginbtn.click();
	}



}
