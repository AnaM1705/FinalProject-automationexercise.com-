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
    public WebElement productImage;

    @FindBy(css=".btn.btn-default.cart")
    public WebElement addToCartBtn;

    @FindBy(className = "product-information")
    public WebElement productInformation;

    @FindBy(id="name")
    public WebElement contactFormName;

    @FindBy(id="email")
    public WebElement contactFormEmail;

    @FindBy(id="review")
    public WebElement contactFormReview;

    @FindBy(id="button-review")
    public WebElement contactFormButton;

    @FindBy(css = ".alert-success.alert")
    public WebElement contactSuccessMessage;



    public void clickOnAddTOCartBtn(){
        addToCartBtn.click();
    }

    public void inputNameContactForm(String name){
        contactFormName.clear();
        contactFormName.sendKeys(name);
    }

    public void inputEmailContactForm(String email){
        contactFormEmail.clear();
        contactFormEmail.sendKeys(email);
    }

    public void inputReviewContactForm(String review){
        contactFormReview.clear();
        contactFormReview.sendKeys(review);
    }

    public void clickContactFormButton(){
        contactFormButton.click();
    }



}



