package Runner;

import Driver.WebAndChromeDriver;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.runner.RunWith;

import static Component.DataConfig.PLATFORM;

@RunWith(Cucumber.class)
@CucumberOptions(features ="src/test/resources/Features",glue = {"StepDefinitions"},

        monochrome = true,
plugin= {"pretty","json:target/cucumber-reports/cucumber.json",
         "html:target/cucumber-reports/cucumber.html"   }
)
public class RunnerTest extends WebAndChromeDriver{

    @Before
    public void openBrowser(){
        openBrowser(PLATFORM);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // Testten sonra kapat
        }
    }

}