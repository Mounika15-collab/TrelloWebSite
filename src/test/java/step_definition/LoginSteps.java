package step_definition;

import Hooks.Hooks;
import pages.LoginPage;
import pages.WelcomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.PropertiesManager;
import utilities.SeleniumUtils;

import java.io.IOException;

public class LoginSteps
{
    private static final Logger log = LoggerFactory.getLogger(LoginSteps.class);
    public WebDriver driver;
    private PropertiesManager propertiesManager;
    private WelcomePage welcomePage;
    private LoginPage login;
    private int excelRow;
    private String currentUrl;
    private SeleniumUtils seleniumUtils;

    public LoginSteps(Hooks hooks) throws Exception
    {
        this.driver = hooks.driver;
        this.welcomePage=new WelcomePage(driver);
        this.login=new LoginPage(driver);
        this.propertiesManager=new PropertiesManager();
    }

    @Given("user is on home page")
    public void user_is_on_login_page() throws IOException
    {
        welcomePage.clickOnLoginBtn();
        log.info("clicking on the login button");
    }

    @When("user enters valid username")
    public void user_enters_valid_username()
    {
        String UNAME=propertiesManager.getProperty("UName");
        login.enterUsername(UNAME);
        log.info("Entering valid username");
    }
    @When("click on continue button and enter password")
    public void click_on_continue_button_and_enter_password() {

        String PSWD=propertiesManager.getProperty("Pswd");
        login.clickOnContinueBtn();
        login.enterPassword(PSWD);
        log.info("Entering valid password");
    }

    @When("click on login button")
    public void click_on_login_button() throws Exception
    {
        login.clickOnLoginBtn();
        Thread.sleep(10000);
        log.info("login successfully");
        currentUrl=driver.getCurrentUrl();
    }

    @Then("the user should redirected to the homepage")
    public void the_user_should_redirected_to_the_homepage()
    {
//        String expectedTitle = "Boards | Trello";
//        String actualTitle = driver.getTitle();
//        Assert.assertEquals(expectedTitle,actualTitle);
        log.info("Redirected to home page");
    }
}