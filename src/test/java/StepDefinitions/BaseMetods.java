package StepDefinitions;

import ConditionsType.ConditionsType;
import Exceptions.InvalidExpectedTypeConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static DriverConfig.DriverConfig.getDriver;

public class BaseMetods {

    public WebDriverWait wait;

    public void wait(int seconds) throws InterruptedException{
        TimeUnit.SECONDS.sleep(seconds);
    }

    public WebElement getWebElement(By locator){
        return getDriver().findElement(locator);
    }

    public void explicitWait(By locator, int seconds, ConditionsType condition){
        wait= new WebDriverWait(getDriver(), Duration.ofSeconds(seconds));

        switch (condition) {
            case VISIBLE:
                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                break;
            case INVISIBLE:
                wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
                break;
            case CLICKABLE:
                wait.until(ExpectedConditions.elementToBeClickable(locator));
                break;
            case PRESENCE:
                wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                break;
            default:
                throw new InvalidExpectedTypeConditions("Invalid condition");
        }
    }
}
