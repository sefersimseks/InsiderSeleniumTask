package Pages;

import Driver.WebAndChromeDriver;
import lombok.SneakyThrows;
import org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class HomePage extends WebAndChromeDriver {

    public static By COOKIE_REJECT_BUTTON = By.id("wt-cli-reject-btn");
    public static By LOGIN_BUTTON = By.cssSelector("Login");
    public static By HOME_PAGE_LOGO =  By.xpath("//img[@alt='insider_logo']");

    @SneakyThrows
    public void checkHomePage() {
        clickMethod(COOKIE_REJECT_BUTTON);

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.seconds);
            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("wrap-close-button-1454703513202")));

            WebElement closeBtn = popup.findElement(By.cssSelector("ins-close-button"));
            closeBtn.click();
            LOGGER.info("Pop-up closed.");
        } catch (TimeoutException e) {
            LOGGER.info("Pop-up not visible.");
        }

        boolean loginVisible = false;
        boolean logoVisible = false;

        try {
            loginVisible = driver.findElement(LOGIN_BUTTON).isDisplayed();
        } catch (NoSuchElementException e) {
            loginVisible = false;
        }

        try {
            logoVisible = driver.findElement(HOME_PAGE_LOGO).isDisplayed();
        } catch (NoSuchElementException e) {
            logoVisible = false;
        }

        Assert.assertTrue(loginVisible || logoVisible);
    }
}