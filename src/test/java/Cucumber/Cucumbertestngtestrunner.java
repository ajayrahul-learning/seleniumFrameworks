package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/java/Cucumber",         // Path to your .feature files
	    glue = "automation.stepDefinitions",         // Package for step definitions
	    monochrome = true,                           // Cleaner console output
	    tags ="@ErrorValidation",
	    plugin = {
	        "pretty",                                // Prints steps in readable format
	        "html:target/cucumber.html",             // HTML report
	        "json:target/cucumber.json"              // (optional) JSON report
	    }
	)
public class Cucumbertestngtestrunner extends AbstractTestNGCucumberTests{

}

//cucumber cannot run  without dependent on Testng or junit based on the code relies.