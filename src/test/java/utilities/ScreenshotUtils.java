package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils
{
//    public static String takeScreenshot(WebDriver driver, String screenshotName) {
//        try {
//            String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
//            TakesScreenshot ts = (TakesScreenshot) driver;
//            File source = ts.getScreenshotAs(OutputType.FILE);
//            String destination = System.getProperty("user.dir") + "src/test/java/Screenshots/" + screenshotName + "_" + dateName + ".png";
//            File finalDestination = new File(destination);
//            FileUtils.copyFile(source, finalDestination);
//
//            System.out.println("Screenshot saved at: " + destination);
//            System.out.println("File exists? " + finalDestination.exists());
//            System.out.println("File size: " + finalDestination.length() + " bytes");
//            return destination;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }

    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            File screenshotDir = new File( "src/test/java/Screenshots/");

            String dateName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            String destination = screenshotDir + "/" + screenshotName + "_" + dateName + ".png";

            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            System.out.println("Source exists? " + source.exists());
            System.out.println("Source size: " + source.length() + " bytes");

            File finalDestination = new File(destination);
            FileUtils.copyFile(source, finalDestination);

            System.out.println("Screenshot saved at: " + finalDestination.getAbsolutePath());
            System.out.println("File exists? " + finalDestination.exists());
            System.out.println("File size: " + finalDestination.length() + " bytes");

            return destination;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
