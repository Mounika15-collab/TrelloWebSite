package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager
{
    private static ExtentReports extent;
    private static final String REPORT_FOLDER = "src/test/java/reports";
    private static final String REPORT_NAME = "ExtentReport.html";
    private static final String OLD_REPORT_PREFIX = "OldGeneratedReport_";

    public static ExtentReports getExtentReports() {
        if (extent == null) {
            String reportPath = getNewReportPath();
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setReportName("Automation Test Report");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("OS","Windows 10");
            extent.setSystemInfo("Browser","Chrome");
            extent.setSystemInfo("Reporter", "Mounika");
        }
        return extent;
    }

    private static String getNewReportPath() {
        File folder = new File(REPORT_FOLDER);
        File reportFile = new File(folder, REPORT_NAME);

        if (reportFile.exists()) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            File oldReport = new File(folder, OLD_REPORT_PREFIX + timestamp + ".html");
            boolean renamed = reportFile.renameTo(oldReport);
            if (!renamed) {
                System.out.println("Failed to rename previous report!");
            }
        }
        return folder.getAbsolutePath() + File.separator + REPORT_NAME;
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
