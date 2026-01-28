package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.SeleniumUtils;

public class BoardsPage extends SeleniumUtils
{
    private WebDriver driver;

    public BoardsPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "button[data-testid='list-composer-button']") private WebElement addListBtn;
    @FindBy(xpath = "//textarea[@data-testid='list-name-textarea']") private WebElement listNameTF;
    @FindBy(xpath = "//button[@type='submit']") private WebElement submitButton;

    private By boardByTitle(String boardTitle)
    {
        return By.xpath("//a[@title='" + boardTitle + "']");
    }

    public void clickOnBoard(String boardTitle)
    {
        System.out.println("Board name received: " + boardTitle);
        driver.findElement(boardByTitle(boardTitle)).click();
    }

    public void clickOnAddList()
    {
       click(addListBtn);
    }

    public void enterListName(String listName)
    {
        sendKeys(listNameTF, listName);
    }

    public void clickOnAddListButton()
    {
        click(submitButton);
    }
}
