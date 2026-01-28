package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

public class HomePage extends SeleniumUtils
{
    private WebDriver driver;

    public HomePage(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver,this);
        this.driver = driver;
    }

    //cookies
    @FindBy(xpath = "//span[text()='Accept all']") private WebElement acceptAllCookies;
    @FindBy(xpath = "//span[text()='Only necessary']") private WebElement onlyNecessaryCookies;

    //your workspace section

    private By boardTitle = By.xpath("//a[contains(@title,'Board_')]");
    @FindBy(xpath = "//a[contains(text(),'Boards')]") private WebElement boardsBtn;

    //Logout
    @FindBy(id = "header-member-menu-avatar") private WebElement profileIcon;
    @FindBy(xpath = "//span[text()='Log out']") private WebElement logoutLink;

    public WebElement clickOnAcceptAllCookies() {
        return acceptAllCookies;
    }

    public WebElement clickOnOnlyNecessaryCookies() {
        return onlyNecessaryCookies;
    }

    public void clickOnBoard() {
        driver.findElement(boardTitle).click();
    }

    public void clickOnBoardsBtn()
    {
        click(boardsBtn);
    }

    public void clickOnProfileLink()
    {
        click(profileIcon);
    }

    public void clickOnLogoutLink()
    {
        click(logoutLink);
    }
}
