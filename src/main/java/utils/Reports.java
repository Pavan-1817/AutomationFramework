package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reports {
	private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
        	
     
            ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/report.html");
            spark.config().setDocumentTitle("TestResult");
            spark.config().setTheme(Theme.DARK);
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
	

}
