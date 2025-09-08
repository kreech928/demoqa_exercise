package demoqa.core;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;


    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(String url) {
        driver.get(url);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement present(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected void type(By locator, String text, boolean clearFirst) {
        WebElement el = visible(locator);
        if (clearFirst) {
            try {
                el.clear();
            } catch (Exception ignored) {
            }
        }
        el.sendKeys(text);
    }

    protected void click(By locator) {
        clickable(locator).click();
    }

    protected void setValueJs(WebElement element, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];" +
                        " arguments[0].dispatchEvent(new Event('input', {bubbles:true}));",
                element, value
        );
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void removeObstructions() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelector('footer')?.remove();" +
                " document.getElementById('fixedban')?.remove();"
        );
    }
}