package Pages;

import Driver.WebAndChromeDriver;
import lombok.SneakyThrows;
import org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CareerPage extends WebAndChromeDriver {

    public static By COMPANY_BUTTON = By.xpath("//a[@id='navbarDropdownMenuLink' and contains(text(),'Company')]");;
    public static By CAREER_BUTTON = By.xpath("//a[contains(text(), 'Career')]");
    public static By LOCATION = By.xpath("//*[contains(text(),'Our Locations')]");
    public static By TEAMS = By.xpath("//h3[contains(text(),'Find your calling')]");
    public static By SEE_ALL_TEAMS_BUTTON =  By.xpath("//a[contains(text(),'See all teams')]");
    public static By LIFE_AT_INSIDER = By.xpath("//div[contains(.,'Life at Insider')]");

    @SneakyThrows
    public void openCareerPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.seconds);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement companyButton = wait.until(ExpectedConditions.elementToBeClickable(COMPANY_BUTTON));
        js.executeScript("arguments[0].click();", companyButton);

        wait.until(ExpectedConditions.visibilityOfElementLocated(CAREER_BUTTON));
        clickMethod(CAREER_BUTTON);
    }

    @SneakyThrows
    public void checkCareerPage() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // check team
        js.executeScript("window.scrollTo(0, document.body.scrollHeight / 2)");
        WebElement teamHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(TEAMS));
        js.executeScript("arguments[0].scrollIntoView(true);", teamHeader);
        Assert.assertTrue(teamHeader.isDisplayed(), "Teams block görünmüyor!");

        WebElement seeAllTeamsButton = wait.until(ExpectedConditions.presenceOfElementLocated(SEE_ALL_TEAMS_BUTTON));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", seeAllTeamsButton);
        clickMethod(SEE_ALL_TEAMS_BUTTON);

        // check location
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOCATION));
        WebElement locationHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(LOCATION));
        js.executeScript("arguments[0].scrollIntoView(true);", locationHeader);
        Assert.assertTrue(locationHeader.isDisplayed(), "Locations block görünmüyor!");

        // check Life at Insider
        WebElement lifeAtInsiderHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(LIFE_AT_INSIDER));
        js.executeScript("arguments[0].scrollIntoView(true);", lifeAtInsiderHeader);
        Assert.assertTrue(lifeAtInsiderHeader.isDisplayed(), "Life at Insider block görünmüyor!");
    }
}