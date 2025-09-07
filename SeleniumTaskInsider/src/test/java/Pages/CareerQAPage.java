package Pages;

import Driver.WebAndChromeDriver;
import lombok.SneakyThrows;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertTrue;

public class CareerQAPage extends WebAndChromeDriver {

    public static By QUALITY_ASSURANCE = By.xpath("//h3[text()='Quality Assurance']");
    public static By QUALITY_ASSURANCE_BUTTON =  By.xpath("//h3[text()='Quality Assurance']/parent::a");
    public static By SEE_ALL_QA_JOBS = By.xpath("//a[contains(text(), 'See all QA jobs')]");
    public static By FILTER_BY_LOCATION = By.id("select2-filter-by-location-container");
    public static By CLEAR_SELECTED_FILTER = By.xpath("//span[@class='select2-selection__clear']");
    public static By LOCATION_ISTANBUL_TURKIYE = By.xpath("//li[contains(@class,'select2-results__option') and text()='Istanbul, Turkiye']");
    public static By QUALITY_ASSURANCE_LIST = By.cssSelector("div.position-list-item[data-team='qualityassurance']");
    public static By JOB_FILTER = By.cssSelector("div.position-list-item[data-team='qualityassurance'][data-location*='istanbul']");
    public static By POSITION_LIST_DIV = By.cssSelector("div.position-list-item");
    public static By POSITION_TITLE = By.cssSelector("p.position-title");
    public static By POSITION_DEPARTMENT = By.cssSelector("span.position-department");
    public static By POSITION_LOCATION= By.cssSelector("div.position-location");
    public static By POSITION_LIST= By.cssSelector(".position-list-item");
    public static By VIEW_BUTTON= By.cssSelector("a.btn");

    @SneakyThrows
    public void goToCareerQualityAssurancePage() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0, 1500);");
        Thread.sleep(2000);
        WebElement qaHeader = wait.until(ExpectedConditions.presenceOfElementLocated(QUALITY_ASSURANCE));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", qaHeader);
        Thread.sleep(1000);
        WebElement qaButton = wait.until(ExpectedConditions.elementToBeClickable(QUALITY_ASSURANCE_BUTTON));
        js.executeScript("arguments[0].click();", qaButton);
        clickMethod(SEE_ALL_QA_JOBS);

        js.executeScript("window.scrollBy(0, 500)");
        Thread.sleep(12000);

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(FILTER_BY_LOCATION));
        dropdown.click();

        try {
            WebElement clearButton = wait.until(ExpectedConditions.elementToBeClickable(CLEAR_SELECTED_FILTER));
            clearButton.click();
        } catch (TimeoutException ignored) {
        }

        WebElement istanbulOption = wait.until(ExpectedConditions.presenceOfElementLocated(LOCATION_ISTANBUL_TURKIYE));
        wait.until(ExpectedConditions.elementToBeClickable(istanbulOption)).click();
    }
    @SneakyThrows
    public void checkPosition() {
        WebDriverWait wait = new WebDriverWait(driver, 15);
        wait.until(ExpectedConditions.presenceOfElementLocated(QUALITY_ASSURANCE_LIST));

        List<WebElement> qaJobsInIstanbul = driver.findElements(JOB_FILTER);
        System.out.println("Number of QA jobs: " + qaJobsInIstanbul.size());
    }

    @SneakyThrows
    public void checkAllJobs() {
        List<WebElement> jobCards = driver.findElements(POSITION_LIST_DIV);

        int validJobCount = 0;

        for (WebElement job : jobCards) {
            String position = job.findElement(POSITION_TITLE).getText().trim();
            String department = job.findElement(POSITION_DEPARTMENT).getText().trim();
            String location = job.findElement(POSITION_LOCATION).getText().trim();

            System.out.println("----");
            System.out.println("POSITION: " + position);
            System.out.println("DEPARTMENT: " + department);
            System.out.println("LOCATION: " + location);

            boolean isPositionValid = position.toLowerCase().contains("quality assurance");
            boolean isDepartmentValid = department.equals("Quality Assurance");
            boolean isLocationValid = location.contains("Istanbul");

            if (isPositionValid && isDepartmentValid && isLocationValid) {
                validJobCount++;
            } else {
                System.out.println(" There is no job at this position");
            }
        }
        System.out.println("Number of listings matching: " + validJobCount);
        assertTrue("No jobs match the filters", validJobCount > 0);
    }


    @SneakyThrows
    public void checkViewRole() {
        List<WebElement> jobCards = driver.findElements(POSITION_LIST);

        WebElement secondJobCard = jobCards.get(1);
        Actions actions = new Actions(driver);
        actions.moveToElement(secondJobCard).perform();
        WebElement viewRoleButton = secondJobCard.findElement(VIEW_BUTTON);
        String originalWindow = driver.getWindowHandle();
        viewRoleButton.click();

        new WebDriverWait(driver, 10).until(d -> driver.getWindowHandles().size() > 1);
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        String pageTitle = driver.getTitle();
        System.out.println("Next Page Title: " + pageTitle);

        String currentURL = driver.getCurrentUrl().toLowerCase();
        assertTrue("URL is correct", currentURL.contains("jobs.lever.co"));
    }
}