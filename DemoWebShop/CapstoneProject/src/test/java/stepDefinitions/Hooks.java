package stepDefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import utils.Base;

public class Hooks extends Base {
	static ExtentSparkReporter spark;
	static ExtentReports extReports;
	static ExtentTest test;

	@BeforeAll
	public static void setUpReports() {
		spark = new ExtentSparkReporter("reports/ExtentReport.html");
		extReports = new ExtentReports();
		extReports.attachReporter(spark);
		extReports.setSystemInfo("Project", "Demo Web Shop");
		extReports.setSystemInfo("Tester", "Nibedita");
	}

	@AfterAll
	public static void completeReports() {
		extReports.flush();
	}

	@Before
	public void setUp(Scenario scenario) {
		launchBrowser();
		test = extReports.createTest(scenario.getName());
	}

	@After
	public void tearDown(Scenario scenario) {
		if (scenario.isFailed()) {
			test.fail("Scenario failed: " + scenario.getName());
		} else {
			test.pass("Scenario passed: " + scenario.getName());
		}
		driver.quit();
	}
}
