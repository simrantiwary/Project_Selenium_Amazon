//package listeners;
//
//import com.aventstack.extentreports.*;
//import org.testng.*;
//import org.testng.xml.XmlSuite;
//import utils.ExtentManager;
//import utils.ScreenshotUtils;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//
//public class TestListener implements ITestListener, ISuiteListener {
//    private static final Logger logger = LogManager.getLogger(TestListener.class);
//
//    // ThreadLocal for thread-safe tests
//    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
//    private static ExtentReports extent;
//
//    @Override
//    public void onStart(ISuite suite) {
//        extent = ExtentManager.getExtentReports();
//        logger.info("Suite started: " + suite.getName());
//    }
//
//    @Override
//    public void onFinish(ISuite suite) {
//        if (extent != null) {
//            extent.flush();
//            logger.info("Extent report flushed. Path: " + ExtentManager.getReportPath());
//        }
//    }
//
//    @Override
//    public void onTestStart(ITestResult result) {
//        String testName = result.getMethod().getMethodName();
//        ExtentTest test = extent.createTest(testName);
//        extentTest.set(test);
//        logger.info("Test started: " + testName);
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        extentTest.get().pass("Test passed");
//        logger.info("Test passed: " + result.getMethod().getMethodName());
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        String testName = result.getMethod().getMethodName();
//        Throwable throwable = result.getThrowable();
//        extentTest.get().fail(throwable);
//
//        // Capture screenshot (ScreenshotUtils returns the path)
//        try {
//            String screenshotPath = ScreenshotUtils.capture(result.getInstanceName(), testName);
//            extentTest.get().addScreenCaptureFromPath(screenshotPath);
//            logger.error("Test failed. Screenshot saved at: " + screenshotPath);
//        } catch (Exception e) {
//            logger.error("Failed to attach screenshot to report", e);
//        }
//    }
//
//    @Override
//    public void onTestSkipped(ITestResult result) {
//        extentTest.get().skip("Test skipped");
//        logger.warn("Test skipped: " + result.getMethod().getMethodName());
//    }
//
//    // other ITestListener methods can be left empty
//    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
//    @Override public void onStart(ITestContext context) {}
//    @Override public void onFinish(ITestContext context) {}
//}
