package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DeleteAccountPage extends BaseTest {

    public DeleteAccountPage (){
        PageFactory.initElements(driver, this);
    }

@FindBy(css="h2[data-qa='account-deleted']")
   public WebElement headerDeletedAccount;

@FindBy(css = "a[data-qa='continue-button']")
   public WebElement continueBtn;


public void clickContinueBtn(){
    continueBtn.click();
}

    //headerDeletedAccount.getText().equals("Account Deleted!")

}
