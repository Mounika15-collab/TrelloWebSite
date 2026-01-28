package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.ExcelReader;
import utilities.PropertiesManager;
import utilities.SeleniumUtils;

import java.io.IOException;

public class LoginPage extends SeleniumUtils
{
    private WebDriver driver;
    private PropertiesManager propertiesManager;
    private ExcelReader excelReader;

    public LoginPage(WebDriver driver) throws IOException {
        super(driver);
        PageFactory.initElements(driver,this);
        this.propertiesManager=new PropertiesManager();
    }

    @FindBy(id = "username-uid1") private WebElement usernameTF;
    @FindBy(id = "login-submit") private WebElement continueBtn;
    @FindBy(name = "password") private WebElement passwordTF;
    @FindBy(xpath = "//span[text()='Log in']") private WebElement loginBtn;

    public void enterUsername(String uname)
    {
        sendKeys(usernameTF, uname);
    }

    public void clickOnContinueBtn()
    {
        click(continueBtn);
    }

    public void enterPassword(String pswd)
    {
        waitForElementToBeVisible(passwordTF);
        sendKeys(passwordTF, pswd);
    }

    public void clickOnLoginBtn()
    {
        click(loginBtn);
    }
}
