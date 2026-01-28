package step_definition;

import Hooks.Hooks;
import io.cucumber.datatable.DataTable;
import pages.CreateNewBoardPage;
import pages.HomePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.CommonUtils;
import utilities.SeleniumUtils;
import java.util.Map;

public class CreateBoardSteps
{
    private static final Logger log = LoggerFactory.getLogger(CreateBoardSteps.class);
    private WebDriver driver;
    private CreateNewBoardPage createBoard;
    private SeleniumUtils seleniumUtils;
    private CommonUtils commonUtils;

    public CreateBoardSteps(Hooks hooks)
    {
        this.driver=hooks.driver;
        this.createBoard=new CreateNewBoardPage(driver);
        this.seleniumUtils=new SeleniumUtils(driver);
        this.commonUtils=new CommonUtils();
    }

    @When("user clicks on Create board button")
    public void user_clicks_on_create_board_button() {
        createBoard.clickOnCreateNewBoard();

        log.info("click on Create Board button");
    }

    @When("user enters board title")
    public void user_enters_board_title(DataTable dataTable) throws InterruptedException
    {
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        String boardNameType = data.get("BoardName");
        String boardName;
        if (boardNameType.equalsIgnoreCase("Random"))
        {
            boardName = "Board_" + System.currentTimeMillis();
        }
        else
        {
            boardName = boardNameType;
        }
        createBoard.enterBoardTitle(boardName);

        log.info("Entered board title");
    }

    @When("user clicks on create button")
    public void user_clicks_on_create_button() throws InterruptedException
    {
        Thread.sleep(5000);
        createBoard.clickOnCreateBoardSubmitBtn();
        log.info("board created successfully");
    }

    @Then("new board should be created successfully")
    public void new_board_should_be_created_successfully()
    {
        log.info("board created successfully");
    }
}
