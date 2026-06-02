package Pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Base.BaseTest.driver;

public class PaymentPage {
    public PaymentPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "active")
    public WebElement paymentNavIcon;

    @FindBy(css = "input[data-qa='name-on-card']")
    public WebElement nameOnCardBox;

    @FindBy(css = "input[data-qa='card-number']")
    public WebElement cardNumberBox;

    @FindBy(css = "input[data-qa='cvc']")
    public WebElement cvcBox;

    @FindBy(css = "input[data-qa='expiry-month']")
    public WebElement monthBox;

    @FindBy(css = "input[data-qa='expiry-year']")
    public WebElement yearBox;

    @FindBy(css = "button[data-qa='pay-button']")
    public WebElement payBtn;

    //-----------------------------------------------

    public void inputNameOnCard(String name){
        nameOnCardBox.clear();
        nameOnCardBox.sendKeys(name);
    }

    public void inputCardNumber(String number){
        cardNumberBox.clear();
        cardNumberBox.sendKeys(number);

    }

    public void inputCVC(String cvc){
        cvcBox.clear();
        cvcBox.sendKeys(cvc);
    }

    public void inputMonth(String month){
        monthBox.clear();
        monthBox.sendKeys(month);
    }

    public void inputYear(String year){
        yearBox.clear();
        yearBox.sendKeys(year);
    }

public void clickOnPayBtn(){
    payBtn.click();
}

}
