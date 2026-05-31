package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseTest {

    public HomePage(){
        PageFactory.initElements(driver, this);
    }


    @FindBy(linkText = "Signup / Login")
public WebElement signUpBtn;

    @FindBy(linkText = "Logout")
public WebElement logOutBtn;

    @FindBy(linkText = "Delete Account")
public WebElement deleteAcountBtn;

        @FindBy(css = ".fa.fa-user")
public WebElement accountIcon;






    //metode
public void clickOnSignUpBtn(){
    signUpBtn.click();
}

public void clickOnLogoutBtn(){
    logOutBtn.click();
}

public void clickOnDeleteAccount(){
    deleteAcountBtn.click();
}





}
