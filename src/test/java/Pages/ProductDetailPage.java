package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Base.BaseTest.driver;

public class ProductDetailPage {

    public ProductDetailPage(){
        PageFactory.initElements(driver, this);
    }

@FindBy(className = "view-product")
    WebElement productImage;

    @FindBy(css=".btn.btn-default.cart")
    WebElement addToCartBtn;

    @FindBy(className = "product-information")
    WebElement productInformation;

    @FindBy(className = "modal-body")
    public WebElement popupBody;

    @FindBy(css=".btn.btn-success.close-modal.btn-block")
    public WebElement popupContinueShoppingBtn;

    @FindBy(linkText = "View Cart")
    public WebElement popupViewCartBtn;

    public void clickOnAddTOCartBtn(){
        addToCartBtn.click();
    }


    public void clickOnPopupViewCartBtn(){
        popupViewCartBtn.click();
    }

    public void clickOnPopupContinueShoppingBtn(){
        popupContinueShoppingBtn.click();
    }



}



