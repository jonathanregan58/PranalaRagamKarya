package Runner;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.example.utils.HelperClass;
import com.steps.Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 

@CucumberOptions(
		
		features = "src/test/resources/Features",
		glue="com.steps"
		,plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		,monochrome = true
		,publish = true
		,tags = "@RegisterMobiPaidPositive"
		
		)
 
public class CucumberRunnerTests extends AbstractTestNGCucumberTests {
	
	
	@BeforeClass
	@Parameters({"browser"})
    public static void setUp(String browser) {
       System.out.println("tes");
       HelperClass.setUpDriver(browser);
    }
 
    
	
}
