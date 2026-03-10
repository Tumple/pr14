package tests;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import utils.AllureAttachments;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public abstract class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @Parameters({"browser", "headless"})
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser,
                      @Optional("false") String headless) {

        boolean isHeadless = Boolean.parseBoolean(headless);

        driver = createDriver(browser, isHeadless);
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        writeEnvironment(browser, headless);
    }

    private WebDriver createDriver(String browser, boolean headless) {
        String b = (browser == null) ? "chrome" : browser.toLowerCase();

        switch (b) {
            case "edge": {
                File driverFile = new File("drivers/msedgedriver.exe");
                if (!driverFile.exists()) {
                    throw new RuntimeException(
                            "Не найден msedgedriver.exe: " + driverFile.getAbsolutePath() 
                    );
                }

                System.setProperty("webdriver.edge.driver", driverFile.getAbsolutePath());

                EdgeOptions eo = new EdgeOptions();
                if (headless) eo.addArguments("--headless=new");
                return new EdgeDriver(eo);
            }

            case "chrome":
            default: {
                ChromeOptions co = new ChromeOptions();
                if (headless) co.addArguments("--headless=new");
                return new ChromeDriver(co);
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (driver != null && result != null && !result.isSuccess()) {
                AllureAttachments.screenshot(driver, "Failure screenshot");
                AllureAttachments.pageSource(driver, "Page source on failure");
            }
        } finally {
            if (driver != null) driver.quit();
        }
    }

    private void writeEnvironment(String browser, String headless) {
        try {
            File dir = new File("target/allure-results");
            if (!dir.exists()) dir.mkdirs();

            File env = new File(dir, "environment.properties");

            String content =
                    "os.name=" + System.getProperty("os.name") + "\n" +
                    "os.version=" + System.getProperty("os.version") + "\n" +
                    "java.version=" + System.getProperty("java.version") + "\n" +
                    "browser=" + browser + "\n" +
                    "headless=" + headless + "\n";

            try (FileOutputStream fos = new FileOutputStream(env, false)) {
                fos.write(content.getBytes(StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            System.out.println("Failed to write Allure environment.properties: " + e.getMessage());
        }
    }
}