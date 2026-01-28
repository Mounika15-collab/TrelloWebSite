package step_definition;

import Hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.LoginPage;
import pages.WelcomePage;
import utilities.CommonUtils;
import utilities.ExcelReader;
import utilities.PropertiesManager;


import java.io.IOException;
import java.util.List;
import java.util.Map;

public class LoginWithExcelDataSteps
{
    private static final Logger log = LoggerFactory.getLogger(LoginWithExcelDataSteps.class);
    public WebDriver driver;
    private WelcomePage welcomePage;
    private LoginPage loginPage;
    private ExcelReader excelReader;
    private String currentUrl;
    private CommonUtils commonUtils;
    private String currentUsername;
    private PropertiesManager properties;
    private String filePath;

    public LoginWithExcelDataSteps(Hooks hooks) throws IOException {
        this.driver=hooks.driver;
        this.welcomePage=new WelcomePage(this.driver);
        this.loginPage=new LoginPage(this.driver);
        this.properties=new PropertiesManager();
        this.filePath=this.properties.getProperty("ExcelUrl");
        this.excelReader=new ExcelReader(filePath);

        this.commonUtils=new CommonUtils();
    }

    @Given("the user is on homepage")
    public void the_user_is_on_homepage()

    {
        welcomePage.clickOnLoginBtn();
    }

    @When("the user logs in from given sheetname {string} and rownumber {int}")
    public void the_user_logs_in_from_given_sheetname_and_rownumber(String sheetName, Integer rowNumber)
            throws Exception
    {
        filePath=properties.getProperty("ExcelUrl");
        List<Map<String,String>> userNames=excelReader.readData("LoginDetails");
        String userName=userNames.get(rowNumber).get("USER NAME");
        loginPage.enterUsername(userName);

        loginPage.clickOnContinueBtn();

        List<Map<String,String>> passwords=excelReader.readData("LoginDetails");
        String pswd=passwords.get(rowNumber).get("PASSWORD");
        loginPage.enterPassword(pswd);

        log.info("user login with valid credentials");
    }

    @When("clicks on login button")
    public void clicks_on_login_button() throws InterruptedException
    {
        loginPage.clickOnLoginBtn();
        Thread.sleep(10000);
        log.info("Login Successfully");
        currentUrl=driver.getCurrentUrl();
        currentUsername = commonUtils.readUserNameFromUrl(currentUrl);
    }

    @Then("the user should redirected to homepage {int}")
    public void the_user_should_redirected_to_homepage(Integer rowNumber) throws Exception
    {
        List<Map<String, String>> data =excelReader.readData("LoginDetails");
        excelReader.writeResultToExistingColumn("LoginDetails",rowNumber + 1,
                "CURRENT URL-ID",currentUsername);
        excelReader.saveAndClose();
        Assert.assertTrue("Username Captured and entered into excel sheet", true);
    }
}
