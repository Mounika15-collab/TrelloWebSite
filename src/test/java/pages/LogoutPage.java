package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

public class LogoutPage extends SeleniumUtils
{
    private WebDriver driver;

    public LogoutPage(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "logout-submit") private WebElement logoutBtn;
    @FindBy(xpath = "//a[text()='Log in to another account']") private WebElement loginAnotherAccountLink;

    public void clickOnLogoutBtn()
    {
        click(logoutBtn);
    }
    public void clickOnLoginAnotherAccountLink()
    {
        click(loginAnotherAccountLink);
    }
}
