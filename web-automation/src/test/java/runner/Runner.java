package runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {
               // "classpath:features/obilet.feature",
                "src/test/java/features/obilet.feature"
        },
//        tags = "omer",
        glue = {"hooks", "steps"},
        plugin = {"pretty",
                "html:target/cucumber-report/cucumber-report.html",
                "json:target/cucumber-report/cucumber-report.json",
                "junit:target/cucumber-report/cucumber-report.xml"
        },
        monochrome = true)
public class Runner extends AbstractTestNGCucumberTests {
}