package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

public class WelcomePage extends SeleniumUtils
{
    private WebDriver driver;

    public WelcomePage(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//a[text()='Log in']")	private WebElement loginBtn;

    public void clickOnLoginBtn()
    {
        click(loginBtn);
    }
}