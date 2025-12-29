package utilities;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getReporter();
    private static ThreadLocal<ExtentTest> testLog = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        testLog.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testLog.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        testLog.get().log(Status.FAIL, result.getThrowable());

        WebDriver driver = DriverFactory.getDriver();

        String screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BASE64);

        testLog.get().addScreenCaptureFromBase64String(screenshot, "Failure Screenshot");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}