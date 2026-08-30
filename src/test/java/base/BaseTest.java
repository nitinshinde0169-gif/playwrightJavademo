package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.ScreenshotUtils;

public class BaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeMethod
	public void setup(Method method) {
		extent = ExtentManager.getInstance();
		test = extent.createTest(method.getName());
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
		page = browser.newPage();
		page.setDefaultTimeout(6000);
	}

	@AfterMethod
	public void teardown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable());
			
			String screenshotPath= ScreenshotUtils.takeScreenshot(page, result.getName());
			
			System.out.println("The system path.. "+screenshotPath);
			String projectPath=System.getProperty("user.dir");
			
			String absoluteScreenshotPath=projectPath+"/"+screenshotPath;
			System.out.println("The absolute path .."+absoluteScreenshotPath);
			
			test.addScreenCaptureFromPath(absoluteScreenshotPath);
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test Pass");
		} else {
			test.skip("Test Skip");
		}
		extent.flush();

		if (browser != null) {
			browser.close();
		}
		if (playwright != null) {
			playwright.close();
		}

	}

}
