package helpers;

import base.DriverManager;
import lombok.SneakyThrows;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static org.junit.Assert.assertTrue;

public class AssertHelper {
    WaitHelper waitHelper = new WaitHelper();

    @SneakyThrows
    public void checkURL(String URL) throws Exception {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        containsElementText(currentUrl, URL);
    }

    @SneakyThrows
    public void containsElementText(String existingText, String expectedtext) {
        assertTrue(existingText + " doesn't contains " + expectedtext + " value!", existingText.contains(expectedtext));
    }

    @SneakyThrows
    public void assertEqualsText(String existingText, String expectedText) {
        Assert.assertEquals(existingText, expectedText);
    }

    @SneakyThrows
    public void assertEqualsList(List<?> existingList, List<?> expectedList) {
        Assert.assertEquals(existingList, expectedList);
    }

    @SneakyThrows
    public void checkElementVisible(By by) {
        Assertions.assertTrue(isElementVisible(by), by.toString() + " elementi görüntülenemedi.");
    }

    @SneakyThrows
    public void checkElementVisible(By by, long timeout) {
        Assertions.assertTrue(isElementVisible(by, timeout), by.toString() + " elementi görüntülenemedi.");
    }

    @SneakyThrows
    public boolean isElementVisible(By by) {

        try {
            waitHelper.waitUntilElementVisible(by);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @SneakyThrows
    public boolean isElementVisible(By by, long timeout) {

        try {
            waitHelper.waitUntilElementVisible(by, timeout);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @SneakyThrows
    public boolean isElementClickable(By by, long timeout) {
        try {
            waitHelper.setFluentWait(timeout).until(ExpectedConditions.elementToBeClickable(by));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
