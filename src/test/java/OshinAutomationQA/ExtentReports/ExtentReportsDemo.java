package OshinAutomationQA.ExtentReports;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsDemo {
	
	ExtentReports extent;
	
	
	@BeforeTest 
	public void config() {
		
		// Extent Reports , Extent Spark Reporter
		
		String path = System.getProperty("user.dir") + "\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	
		reporter.config().setReportName("Web automation results");
		reporter.config().setDocumentTitle("First report");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Oshin");
		
	}
	
@Test
public void initialDemo() {
	
	ExtentTest test = extent.createTest("Testing");
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	
	driver.get("https://rahulshettyacademy.com/");
	String title = driver.getTitle();
	System.out.println(title);
	String currentURL = driver.getCurrentUrl();
	System.out.println(currentURL);
	test.addScreenCaptureFromBase64String(currentURL);
	test.fail("Results do not match");
	extent.flush();
	driver.quit();
}
}
