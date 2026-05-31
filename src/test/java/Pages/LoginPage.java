package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Base.BaseTest.driver;

public class LoginPage {


    public LoginPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy (css="input[data-qa='login-email']")
    public WebElement emailLogInField;

    @FindBy (css="input[data-qa='login-password']")
    public WebElement passwordField;

    @FindBy (css="button[data-qa='login-button']")
    public WebElement loginBtn;

    @FindBy(css="input[data-qa='signup-name']")
    public WebElement nameField;

    @FindBy(css="input[data-qa='signup-email']")
    public WebElement emailSignUpField;

    @FindBy(css="button[data-qa='signup-button']")
    public  WebElement signUpBtn;



    //*************metode

    public void inputEmailLogInField(String email){
        emailLogInField.clear();
        emailLogInField.sendKeys(email);
    }

    public void inputPasswordField(String password){
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginBtn(){
        loginBtn.click();
    }

    public void inputNameField(String name){
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void inputEmailSignUpField(String email){
        emailSignUpField.clear();
        emailSignUpField.sendKeys(email);

    }
    public void clickSignUpBtn(){
        signUpBtn.click();
    }



}
