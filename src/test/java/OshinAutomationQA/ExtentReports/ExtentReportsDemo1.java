//package OshinAutomationQA.ExtentReports;
//
//public class ExtentReportsDemo1 {
//
//}

package OshinAutomationQA.ExtentReports;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsDemo1 {

    ExtentReports extent;

    @BeforeTest
    public void config() {
        // Reports folder path
        String reportDir = System.getProperty("user.dir") + "\\reports\\";
        String baseName = "test";
        String extension = ".html";
        String filePath = "";

        // Create reports directory if it doesn't exist
        new File(reportDir).mkdirs();

        // Find a unique filename like index.html, index1.html, index2.html, ...
        for (int i = 0; ; i++) {
            if (i == 0) {
                filePath = reportDir + baseName + extension;
            } else {
                filePath = reportDir + baseName + i + extension;
            }

            File file = new File(filePath);
            if (!file.exists()) {
                break; // Found available filename
            }
        }

        // Setup ExtentSparkReporter with the unique file path
        ExtentSparkReporter reporter = new ExtentSparkReporter(filePath);
        reporter.config().setReportName("Web automation results");
        reporter.config().setDocumentTitle("Test Report");

        // Attach reporter to ExtentReports instance
        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Oshin");

        System.out.println("Report will be saved at: " + filePath);
    }

    @Test
    public void initialDemo() {
        extent.createTest("Testing");

        // Optional: Uncomment the following line if you use WebDriverManager
        // WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.get("https://rahulshettyacademy.com/");
        String title = driver.getTitle();
        System.out.println("Page title: " + title);

        driver.quit();

        // Write everything to the report
        extent.flush();
    }
}
