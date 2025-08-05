package tests;

import com.aventstack.extentreports.*;
import framework.pages.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import framework.utils.ExtentReportManager;
import framework.base.DriverFactory;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class Test {
    private WebDriver driver;
    private Page page;
    private ExtentReports extent;
    private ExtentTest test;

    @BeforeAll
    public void setupReport() {
        extent = ExtentReportManager.getInstance();
    }

    @BeforeEach
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.get("");
        page = new Page(driver);
        test = extent.createTest("", "");
    }

    @org.junit.jupiter.api.Test
    public void choucair() {

    }


    @AfterEach
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @AfterAll
    public void flushReport() {
        extent.flush();
    }
}
