package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TopBanner extends BaseTest {

    public TopBanner() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css="a[href='/products']")
    public WebElement productsBtn;

    @FindBy(linkText = "Signup / Login")
    public WebElement signUpBtn;

    @FindBy(linkText = "Logout")
    public WebElement logOutBtn;

    @FindBy(linkText = "Delete Account")
    public WebElement deleteAcountBtn;

    @FindBy(css="a[href='/contact_us']")
    public WebElement contactUsBtn;

    @FindBy(css = ".fa.fa-user")
    public WebElement accountIcon;

    @FindBy(css = "a[href='/view_cart']")
    public WebElement cartIcon;


    //metode

    public void clickOnProductsBtn(){
        productsBtn.click();
    }

    public void clickOnSignUpBtn() {
        signUpBtn.click();
    }

    public void clickOnLogoutBtn() {
        logOutBtn.click();
    }

    public void clickOnDeleteAccount() {
        deleteAcountBtn.click();
    }

    public void clickOnCartIcon() {
        cartIcon.click();
    }

    public void clickOnContactUs(){
        contactUsBtn.click();
    }


}
