package Hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.Reporting.EmailUtils;
import utilities.ExtentReportManager;
import utilities.PropertiesManager;
import utilities.Reporting.EmailBodyBuilder;
import utilities.Reporting.ReportData;

import javax.mail.MessagingException;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Hooks
{
    private static final Logger log = LoggerFactory.getLogger(Hooks.class);
    private static PropertiesManager properties;
    private ExtentTest extentTest;
    private static ExtentReports extent;
    public WebDriver driver;

    private static int passed = 0;
    private static int failed = 0;
    private static int skipped = 0;

    private static Map<String, int[]> breakdown = new LinkedHashMap<>();
    private static List<String> failedTests = new ArrayList<>();

    @BeforeAll
    public static void beforeAll() throws IOException
    {
        log.info("===== Test Execution Started =====");
        extent = ExtentReportManager.getExtentReports();
        properties = new PropertiesManager();
    }

    @Before
    public void beforeScenario(Scenario scenario)
    {
        extentTest = extent.createTest(scenario.getName());
        String url = properties.getProperty("Url");
        String browser = System.getProperty("browser");

        if (browser == null || browser.isEmpty()) {
            browser = properties.getProperty("Browser");
        }

        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Invalid Browser: " + browser);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get(url);

        log.info("Scenario Started: {}", scenario.getName());
    }


    @After
    public void afterScenario(Scenario scenario) throws IOException
    {
        String featureName = scenario.getUri().getPath();
        featureName = featureName.substring(featureName.lastIndexOf("/") + 1);
        featureName = featureName.replace(".feature", "");
        featureName = featureName.replace("_", " ");

        breakdown.putIfAbsent(featureName, new int[]{0, 0, 0, 0});
        int[] stats = breakdown.get(featureName);

        stats[0]++;

        if (scenario.isFailed()) {

            stats[2]++;
            failed++;
            failedTests.add(scenario.getName());

            String base64Screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BASE64);

            extentTest.fail("Failed",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

        } else if (scenario.getStatus() == Status.SKIPPED) {

            stats[3]++;
            skipped++;
            extentTest.skip("Skipped");

        } else {

            stats[1]++;
            passed++;
            extentTest.pass("Passed");
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterAll
    public static void afterAll() throws MessagingException, IOException {
        ExtentReportManager.flushReport();
        log.info("===== Test Execution Finished =====");
        
        int total = passed + failed + skipped;


        ReportData reportData = new ReportData(
                total,
                passed,
                failed,
                skipped,
                breakdown,
                failedTests
        );

        //String toEmails = "venugopal.gaddam@optimworks.com,manideep.bojjapuri@optimworks.com,rohini.nemaliga@optimworks.com";
        String htmlBody = EmailBodyBuilder.buildHtmlReport(reportData, "TrelloWebsite");


        EmailUtils.sendEmailWithAttachment(
                "smtp.gmail.com",
                "587",
                "mounika.divamdinneshavukarla@optimworks.com",
                "tydy pyau oune yrze", "dsmounikareddy15@gmail.com",
                "Automation Report – TrelloWebsite",
                htmlBody,
                "src/test/java/reports/ExtentReport.html"
        );
    }
}

