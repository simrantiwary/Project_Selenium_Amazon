//package utils;
//
//public class ExtentManager {
//	
//	package utils;
//
//	import com.aventstack.extentreports.ExtentReports;
//	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//	import java.nio.file.Paths;
//
//	public class ExtentManager {
//	    private static ExtentReports extent;
//	    private static final String REPORT_PATH = "target/extent-report/extent-report.html";
//
//	    public synchronized static ExtentReports getExtentReports() {
//	        if (extent == null) {
//	            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
//	            spark.config().setDocumentTitle("Amazon Automation Report");
//	            spark.config().setReportName("Amazon POM Test Results");
//
//	            extent = new ExtentReports();
//	            extent.attachReporter(spark);
//	            extent.setSystemInfo("OS", System.getProperty("os.name"));
//	            extent.setSystemInfo("Java", System.getProperty("java.version"));
//	        }
//	        return extent;
//	    }
//
//	    public static String getReportPath() {
//	        return Paths.get(REPORT_PATH).toAbsolutePath().toString();
//	    }
//	}
//
//
//}
