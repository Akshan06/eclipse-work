package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = { "src//test//java//features"},
glue = { "stepDefinitions"},tags="@bg")

public class TestRunner2 extends AbstractTestNGCucumberTests {
  
}
