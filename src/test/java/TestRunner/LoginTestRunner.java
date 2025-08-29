package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src\\test\\resources\\features",
		glue = {"StepDefinitions","Hooks"},
		plugin = {"pretty","html:target/MonteCarloReport.html"}
		)

public class LoginTestRunner {

}
