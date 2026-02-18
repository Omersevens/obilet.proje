package helpers;

import base.DriverManager;
import lombok.SneakyThrows;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ElementActionsHelper {

    private WebDriverWait wait;
    private WaitHelper waitHelper = new WaitHelper();

    @SneakyThrows
    public void click(By by) throws Exception {
        waitHelper.waitUntilElementVisible(by);
        waitHelper.waitUntilElementClickable(by);
        DriverManager.getDriver().findElement(by).click();
    }

    @SneakyThrows
    public void clickElementJs(By by) throws Exception {
        waitHelper.waitUntilElementVisible(by);
        waitHelper.waitUntilElementClickable(by);
        WebElement setElement = DriverManager.getDriver().findElement(by);
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", setElement);
    }

    @SneakyThrows
    public void enterText(By by, String input) throws Exception {
        waitHelper.waitUntilElementVisible(by);
        click(by);
        DriverManager.getDriver().findElement(by).sendKeys(input);
    }

    @SneakyThrows
    public String getValue(By by) throws Exception {
        waitHelper.waitAndFindElement(by);
        wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        return DriverManager.getDriver().findElement(by).getAttribute("value");
    }

    @SneakyThrows
    public String getText(By by) throws Exception {
        waitHelper.waitAndFindElement(by);
        return DriverManager.getDriver().findElement(by).getText();
    }

    @SneakyThrows
    public List<WebElement> getElementList(By by) throws Exception {
        waitHelper.waitAndFindElement(by);
        return DriverManager.getDriver().findElements(by);
    }

    @SneakyThrows
    public String getTextorValue(By by) throws Exception {
        waitHelper.waitAndFindElement(by);
        if (getValue(by) == null) {
            return DriverManager.getDriver().findElement(by).getText();
        } else {
            return DriverManager.getDriver().findElement(by).getAttribute("value");
        }
    }

    @SneakyThrows
    public void selectOptionByValue(By by, String option) throws Exception {
        waitHelper.waitAndFindElement(by);
        Select selectBox = new Select(DriverManager.getDriver().findElement(by));
        selectBox.selectByValue(option);
    }

    @SneakyThrows
    public void selectOptionByText(By by, String option) throws Exception {
        waitHelper.waitAndFindElement(by);
        Select selectBox = new Select(DriverManager.getDriver().findElement(by));
        selectBox.selectByVisibleText(option);
    }

    public void selectOption(By by, String option) {
    }
}
