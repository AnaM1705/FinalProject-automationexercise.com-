package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PopupElement extends BaseTest {

    public PopupElement(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "modal-body")
    public WebElement popupBody;

    @FindBy(css=".btn.btn-success.close-modal.btn-block")
    public WebElement popupContinueShoppingBtn;

    @FindBy(linkText = "View Cart")
    public WebElement popupViewCartBtn;

    @FindBy(linkText = "Register / Login")
    public WebElement popupRegisterLoginBtn;

    @FindBy(css=".btn.btn-success.close-checkout-modal.btn-block")
    public WebElement popupContinueToCartBtn;


    public void clickOnPopupViewCartBtn(){
        popupViewCartBtn.click();
    }
    public void clickOnPopupContinueShoppingBtn(){
        popupContinueShoppingBtn.click();
    }

    public void clickOnPopupRegisterLoginBtn(){
        popupRegisterLoginBtn.click();
    }

    public void clickOnPopupContinueToCartBtn(){
        popupContinueToCartBtn.click();
    }



}
