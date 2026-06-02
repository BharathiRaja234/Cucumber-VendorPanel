package Test_Runner;


import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.Base_Class.Base_Class;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\HP\\eclipse-workspace\\Locatevendortel\\src\\test\\java\\Features\\login.feature", glue = "com.StepDefinition",plugin = {"pretty", "html:target/html/repot.html"})



public class TestRunner extends Base_Class {
		@BeforeClass
		public static void Startup() {
			driver= Base_Class.Browser_lauch();
			maximize();	
			
			
		}
		
		@AfterClass
		public static void end() {
			//driver.close();
		}

	}


