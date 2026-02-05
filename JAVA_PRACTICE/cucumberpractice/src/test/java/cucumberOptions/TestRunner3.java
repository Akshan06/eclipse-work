package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = { "src//test//java//features"},
glue = { "stepDefinitions"},tags="@outline")

public class TestRunner3 extends AbstractTestNGCucumberTests {
  
}
