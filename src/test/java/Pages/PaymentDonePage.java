package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Base.BaseTest.driver;

public class PaymentDonePage {

    public PaymentDonePage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "h2[data-qa='order-placed']")
    public WebElement orderPlacedTitle;

    @FindBy(css = ".btn.btn-default.check_out")
    public WebElement downloadInvoiceBtn;

    @FindBy(css = "a[data-qa='continue-button']")
    public WebElement continueBtn;

    public void clickOnDownloadInvoiceBtn(){
        downloadInvoiceBtn.click();
    }

    public void clickOnContinueBtn(){
        continueBtn.click();
    }


}
