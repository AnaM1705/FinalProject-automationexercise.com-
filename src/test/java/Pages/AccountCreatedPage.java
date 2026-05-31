package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Base.BaseTest.driver;

public class AccountCreatedPage {
    public AccountCreatedPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(css= "h2[data-qa='account-created']")
    public WebElement accountCreatedTitle;

    @FindBy(css="a[data-qa='continue-button']")
    public WebElement continueBtn;

  //  @FindBy(id="dismiss-button")
    @FindBy(css = "div[class='continue-prompt-text']")
    public WebElement dismissPopupBtn;


    public void clickContinueBtn(){
        continueBtn.click();
    }

    public void clickOnDismissPopupBtn(){
        dismissPopupBtn.click();
    }




}
