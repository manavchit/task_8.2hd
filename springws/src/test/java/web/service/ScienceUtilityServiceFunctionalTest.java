package web.service;

import org.junit.Test;
import org.junit.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScienceUtilityServiceFunctionalTest {

    // ChromeDriver setup method
    private WebDriver createDriver() {
        System.setProperty("webdriver.chrome.driver",
            "C:\\Users\\manav\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

        return new ChromeDriver();
    }

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void takeScreenshot(WebDriver driver, String fileName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("screenshots/" + fileName);

            dest.getParentFile().mkdirs();

            Files.copy(
                src.toPath(),
                dest.toPath(),
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved: " + dest.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("Screenshot failed");
            e.printStackTrace();
        }
    }

    private void fillScienceForm(WebDriver driver, String mass, String acceleration, String result, String fileTag) {
        driver.get("http://localhost:8080/q6");
        sleep(1);

        takeScreenshot(driver, fileTag + "_before.png");

        driver.findElement(By.name("mass")).clear();
        driver.findElement(By.name("mass")).sendKeys(mass);

        driver.findElement(By.name("acceleration")).clear();
        driver.findElement(By.name("acceleration")).sendKeys(acceleration);

        driver.findElement(By.name("result")).clear();
        driver.findElement(By.name("result")).sendKeys(result);

        takeScreenshot(driver, fileTag + "_after.png");

        driver.findElement(By.name("result")).submit();
    }

    @Test
    public void testQ6_CorrectForce() {
        WebDriver driver = createDriver();

        try {
            fillScienceForm(driver, "2", "3", "6", "q6_correct");

            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/end"));

            Assert.assertTrue(driver.getCurrentUrl().contains("/end"));
            System.out.println("Q6: Correct force - PASSED");

        } finally {
            driver.quit();
        }
    }

    @Test
    public void testQ6_WrongForce() {
        WebDriver driver = createDriver();

        try {
            fillScienceForm(driver, "2", "3", "9", "q6_wrong");

            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q6"));

            Assert.assertTrue(driver.getCurrentUrl().contains("/q6"));
            System.out.println("Q6: Wrong force - PASSED");

        } finally {
            driver.quit();
        }
    }

    @Test
    public void testQ6_BlankFields() {
        WebDriver driver = createDriver();

        try {
            fillScienceForm(driver, "", "", "", "q6_blank");

            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q6"));

            Assert.assertTrue(driver.getCurrentUrl().contains("/q6"));
            System.out.println("Q6: Blank fields - PASSED");

        } finally {
            driver.quit();
        }
    }

    @Test
    public void testQ6_NonNumericInput() {
        WebDriver driver = createDriver();

        try {
            fillScienceForm(driver, "two", "three", "six", "q6_nonnumeric");

            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q6"));

            Assert.assertTrue(driver.getCurrentUrl().contains("/q6"));
            System.out.println("Q6: Non-numeric input - PASSED");

        } finally {
            driver.quit();
        }
    }

    @Test
    public void testQ6_NegativeMassOrAccel() {
        WebDriver driver = createDriver();

        try {
            fillScienceForm(driver, "-2", "3", "-6", "q6_negative");

            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/q6"));

            Assert.assertTrue(driver.getCurrentUrl().contains("/q6"));
            System.out.println("Q6: Negative input - PASSED");

        } finally {
            driver.quit();
        }
    }

    @Test
    public void testQ6_LargeInput() {
        WebDriver driver = createDriver();

        try {
            fillScienceForm(driver, "1000000", "1000", "1000000000", "q6_large");

            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.urlContains("/end"));

            Assert.assertTrue(driver.getCurrentUrl().contains("/end"));
            System.out.println("Q6: Large input - PASSED");

        } finally {
            driver.quit();
        }
    }

    @Test
    public void testScreenshotFunctionIndependently() {
        WebDriver driver = createDriver();

        try {
            driver.get("http://localhost:8080/q6");

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Assert.assertTrue("Screenshot should exist", srcFile.exists());

            takeScreenshot(driver, "screenshot_direct_test.png");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Screenshot logic failed unexpectedly.");

        } finally {
            driver.quit();
        }
    }
}