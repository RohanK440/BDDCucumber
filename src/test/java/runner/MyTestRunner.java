package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions
(
	features = "src/test/java/feature",
	glue = "stepdefination",
	plugin = {"pretty","html:target/TestReort.html"},
	monochrome = true

)


public class MyTestRunner extends AbstractTestNGCucumberTests{

	

}
