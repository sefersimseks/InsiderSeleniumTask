package StepDefinitions;


import Component.DataConfig;
import Driver.WebAndChromeDriver;
import Pages.CareerPage;
import Pages.CareerQAPage;
import Pages.HomePage;
import Utils.Hook;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import lombok.SneakyThrows;

import static Component.DataConfig.PLATFORM;

public class LoginPage {

    WebAndChromeDriver webAndChromeDriver = new WebAndChromeDriver();
    DataConfig data = new DataConfig();
    HomePage homePage = new HomePage();
    CareerPage careerPage = new CareerPage();
    CareerQAPage careerQAPage = new CareerQAPage();
    Scenario scenario;
    Hook hooks = new Hook();

    @Before
    public void Setup(Scenario scenario) {
        this.scenario = scenario;
        webAndChromeDriver = new WebAndChromeDriver();
    }
    @After
    public void CleanUp() {
        scenario.log("<-<-<-<-<-<-<-<-<-<-<---End " + scenario.getUri() + " Scenario # " + scenario.getLine() + " <-<-<-<-<-<-<-<-<-");
        hooks.endTest(scenario);
    }
    @Given("OPEN BROWSER AND HOME PAGE")
    public void open_browser() {
        data.properties();
        webAndChromeDriver.openBrowser(PLATFORM);
    }
    @SneakyThrows
    @When("CHECK HOME PAGE IS OPENED OR NOT")
    public void checkHomePage() {
        homePage.checkHomePage();
    }

    @SneakyThrows
    @Given("OPEN CAREER PAGE")
    public void open_career_page() {
        careerPage.openCareerPage();
    }

    @SneakyThrows
    @When("CHECK CAREER PAGE")
    public void check_career_page() {
        careerPage.checkCareerPage();
    }

    @SneakyThrows
    @When("OPEN QA CAREER AND FILTER JOB")
    public void user_open_qa_career_and_filter_job() {
        careerQAPage.goToCareerQualityAssurancePage();
    }

    @SneakyThrows
    @When("CHECK LOCATION")
    public void check_location() {
        careerQAPage.checkPosition();
    }

    @SneakyThrows
    @When("CHECK ALL JOB")
    public void check_all_job() {
        careerQAPage.checkAllJobs();
    }
    @SneakyThrows
    @When("CHECK VIEW ROLE")
    public void check_view_role() {
        careerQAPage.checkViewRole();
    }

}
