package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class CommonUtils
{
    public int generateRandomNumber(int num)
    {
        Random rand = new Random();
        int randomNum = rand.nextInt(num);
        return randomNum;
    }

    public String readUserNameFromUrl(String url)
    {
        String[] parts = url.split("/");
        return parts[4];
    }

    public static String getTimeStamp()
    {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }
}
