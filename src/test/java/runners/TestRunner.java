package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue={"stepDefinitions"},
    plugin = {"pretty","html:cucumber-taget/cucumber-reports.html"},
    tags = "@ui"
)

public class TestRunner extends AbstractTestNGCucumberTests{

}
