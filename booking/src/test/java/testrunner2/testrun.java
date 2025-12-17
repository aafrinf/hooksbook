package testrunner2;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;
@CucumberOptions(
		features =  "src/test/java/features",
		dryRun  = !true,
		glue = {"stepdefinitions2","hooks"},
				plugin = {
		                "pretty",
		                "html:target/CucumberReports/report.html",
		                "json:target/CucumberReports/report.json"
		        },
		snippets = SnippetType.CAMELCASE 
)		
public class testrun  extends AbstractTestNGCucumberTests{

}
