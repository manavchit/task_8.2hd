package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.nio.file.Files;

public class DateUtilityServiceFunctionalTest {

    private WebDriver driver;

    private void setUp() {
    	System.setProperty("webdriver.chrome.driver",
    	        "C:\\Users\\manav\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe"); // update as needed

        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless");
        options.addArguments("--disable-gpu");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(10, java.util.concurrent.TimeUnit.SECONDS);
    }

    private void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void takeScreenshot(String fileName) {
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File("screenshots/" + fileName);
            destFile.getParentFile().mkdirs();
            Files.copy(srcFile.toPath(), destFile.toPath());
            System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Failed to take screenshot.");
        }
    }

    private void fillDateForm(String url, String date, String days, String result, String testName) {
        driver.get(url);

        takeScreenshot(testName + "_before.png");

        driver.findElement(By.name("date")).clear();
        driver.findElement(By.name("date")).sendKeys(date);

        driver.findElement(By.name("days")).clear();
        driver.findElement(By.name("days")).sendKeys(days);

        driver.findElement(By.name("result")).clear();
        driver.findElement(By.name("result")).sendKeys(result);

        takeScreenshot(testName + "_after.png");

        driver.findElement(By.name("result")).submit();
    }

    @Test
    public void testQ4_CorrectDateBefore() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q4", "2024-05-20", "5", "2024-05-15", "Q4_CorrectDateBefore");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q5"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q5"));
        } finally {
            tearDown();
        }
    }

    @Test
    public void testQ4_WrongDateBefore() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q4", "2024-05-20", "5", "WRONG_DATE", "Q4_WrongDateBefore");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q4"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q4"));
        } finally {
            tearDown();
        }
    }

    @Test
    public void testQ5_CorrectDateAfter() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q5", "2024-05-20", "5", "2024-05-25", "Q5_CorrectDateAfter");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q6"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q6"));
        } finally {
            tearDown();
        }
    }

    @Test
    public void testQ5_WrongDateAfter() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q5", "2024-05-20", "5", "WRONG_DATE", "Q5_WrongDateAfter");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q5"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q5"));
        } finally {
            tearDown();
        }
    }

    @Test
    public void testQ4_BlankFields() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q4", "", "", "", "Q4_BlankFields");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q4"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q4"));
        } finally {
            tearDown();
        }
    }

    @Test
    public void testQ4_InvalidFormat() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q4", "20/05/2024", "5", "2024-05-15", "Q4_InvalidFormat");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q4"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q4"));
        } finally {
            tearDown();
        }
    }

    @Test
    public void testQ5_NonNumericDays() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q5", "2024-05-20", "five", "2024-05-25", "Q5_NonNumericDays");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q5"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q5"));
        } finally {
            tearDown();
        }
    }

    @Test
    public void testQ5_ValidFutureDate() {
        setUp();
        try {
            fillDateForm("http://localhost:8080/q5", "2030-01-01", "10", "2030-01-11", "Q5_ValidFutureDate");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q6"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/q6"));
        } finally {
            tearDown();
        }
    }
}