package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BaseTest {

    public CheckoutPage(){
        PageFactory.initElements(driver, this);
    }


    @FindBy(className = "active")
    public WebElement checkoutNavIcon;

    @FindBy(id="address_delivery")
    public WebElement addressDeliveryBox;

    @FindBy(id="address_invoice")
    public WebElement addressBillingBox;

    @FindBy(id="cart_info")
    public WebElement cartInformation;

    @FindBy(css=".btn.btn-default.check_out")
    public WebElement placeOrderBtn;


    public void clickOnPlaceOrder(){
        placeOrderBtn.click();
    }

}
