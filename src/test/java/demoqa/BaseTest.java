package demoqa;

import demoqa.core.DriverFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;


public abstract class BaseTest {
    protected static WebDriver driver;
    protected static String baseUrl;


    @BeforeAll
    static void setupAll() {
        driver = DriverFactory.create();
        baseUrl = System.getProperty("baseUrl", "https://demoqa.com");
    }


    @AfterAll
    static void tearDownAll() {
        if (driver != null) driver.quit();
    }
}
