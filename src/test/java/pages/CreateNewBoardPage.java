package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

public class CreateNewBoardPage extends SeleniumUtils
{
    private WebDriver driver;

    public CreateNewBoardPage(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = "[data-testid='create-board-tile']>div") private WebElement createNewBoard;
    @FindBy(xpath = "//h2[text()='Create board']") private WebElement createBoardPopup;
    @FindBy(xpath = "//input[@data-testid='create-board-title-input']") private WebElement createBoardTitleTF;
    @FindBy(xpath= "//button[@data-testid='create-board-submit-button']")private WebElement createBoardSubmitBtn;

    public void clickOnCreateNewBoard()
    {
        waitForElementToBeVisible(createNewBoard);
        click(createNewBoard);
    }
    public void enterBoardTitle(String boardTitle)
    {
        moveToElement(createBoardPopup);
        Assert.assertTrue("create board text field is not visible", isElementVisible(createBoardPopup));
        sendKeys(createBoardTitleTF, boardTitle);
    }

    public void clickOnCreateBoardSubmitBtn()
    {
        click(createBoardSubmitBtn);
    }
}
