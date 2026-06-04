package Test;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class SignUpTest extends BaseTest {


    private static final Logger log = LoggerFactory.getLogger(SignUpTest.class);
    String test = "test";


    @BeforeMethod
    public void setUpPage() {

        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.navigate().to("https://automationexercise.com/");

        topBanner = new TopBanner();
        loginPage = new LoginPage();
        signUpPage = new SignUpPage();
        accountCreatedPage = new AccountCreatedPage();
        deleteAccountPage = new DeleteAccountPage();

    }

    public void signUp() throws InterruptedException {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickSignUpBtn();

        signUpPage.clickMrsBtn();
        //full name i email imamo
        signUpPage.inputPassword(excelReader.getStringData("SignUpForm", 1, 1));
        signUpPage.selectDay(String.valueOf(excelReader.getIntegerData("SignUpForm", 2, 1)));
        signUpPage.selectMonth(excelReader.getStringData("SignUpForm", 3, 1));
        signUpPage.selectYear(String.valueOf(excelReader.getIntegerData("SignUpForm", 4, 1)));
        scrollToElement(signUpPage.newsletterCheckbox);
        signUpPage.selectNewsletter();
        signUpPage.selectOffers();
        signUpPage.inputFirstName(excelReader.getStringData("SignUpForm", 5, 1));
        signUpPage.inputLastName(excelReader.getStringData("SignUpForm", 6, 1));
        signUpPage.inputCompany(excelReader.getStringData("SignUpForm", 7, 1));
        signUpPage.inputAddress1(excelReader.getStringData("SignUpForm", 8, 1));
        signUpPage.inputAddress2(excelReader.getStringData("SignUpForm", 9, 1));
        signUpPage.selectCountry(excelReader.getStringData("SignUpForm", 10, 1));
        signUpPage.inputState(excelReader.getStringData("SignUpForm", 11, 1));
        signUpPage.inputCity(excelReader.getStringData("SignUpForm", 12, 1));
        signUpPage.inputZipcode(String.valueOf(excelReader.getIntegerData("SignUpForm", 13, 1)));
        signUpPage.inputMobileNumber(excelReader.getStringData("SignUpForm", 14, 1));
        Thread.sleep(2000);
        scrollToElement(signUpPage.createAccountBtn);
        signUpPage.clickCreateAccountBtn();
    }

    public void logIn(){
        topBanner.clickOnSignUpBtn();
        loginPage.inputEmailLogInField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.inputPasswordField(excelReader.getStringData("SignUpForm", 1, 1));
        loginPage.clickLoginBtn();
    }

    public void logOut(){
        topBanner.clickOnLogoutBtn();
    }



    //#TC-SUF1
    @Test(priority = 1)
    public void userCanSignUp() throws InterruptedException {

        signUp();
        //driver.navigate().refresh();
        //asertacije
        //if url is "/account_created"
        //Thread.sleep(2000);
        // driver.switchTo().alert().accept();
        Assert.assertTrue(driver.getCurrentUrl().contains("https://automationexercise.com/account_created"));
        //if page displays "Account created" message
        //  System.out.println(accountCreatedPage.accountCreatedTitle.getText());
        Assert.assertTrue(accountCreatedPage.accountCreatedTitle.getText().equalsIgnoreCase("Account Created!"));
        //if "continue" button is enabled
        Assert.assertTrue(accountCreatedPage.continueBtn.isDisplayed());
       // Thread.sleep(2000);
        accountCreatedPage.clickContinueBtn();
        //driver.navigate().refresh();


      //  Thread.sleep(2000);
        //Assertions
        //if logout button is available
       // Assert.assertTrue(topBanner.logOutBtn.isDisplayed());

        //if delete account button is available
        Assert.assertTrue(topBanner.deleteAcountBtn.isDisplayed());
        //if our username is displayed
        Assert.assertTrue(topBanner.accountIcon.isDisplayed());


    }

    //#TC-SO1
    @Test(priority = 2)
    public void userCanLogOut() throws InterruptedException {
        logIn();
      logOut();

        driver.navigate().refresh();

        Thread.sleep(2000);
        Assert.assertTrue(topBanner.signUpBtn.isDisplayed());
    }

    //
    @Test(priority = 3)
    public void userCantCreateANewProfileWithExistingEmail() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickSignUpBtn();

        //driver.navigate().refresh();

        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertNotEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    //#TC-SUF2
    @Test(priority = 4)
    public void userCantSignUpWithoutName() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickSignUpBtn();

        driver.navigate().refresh();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    //#TC-SUF2
    @Test(priority = 5)
    public void userCantSignUpWithoutEmail() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.clickSignUpBtn();

        driver.navigate().refresh();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    //#TC-SUF3
    //this test always fails
    @Test(priority = 6)
    public void userCantSignUpWithInvalidNameFormat() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 2));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickSignUpBtn();

        //driver.navigate().refresh();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    //#TC-SUF4
    @Test(priority = 7)
    public void userCantSignUpWithInvalidEmailFormat1() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 4, 3));
        loginPage.clickSignUpBtn();

        driver.navigate().refresh();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }


    @Test(priority = 8)
    public void userCantSignUpWithInvalidEmailFormat2() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 1, 3));
        loginPage.clickSignUpBtn();

        driver.navigate().refresh();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    //#TC-SUF5
    //this test always fails
    @Test(priority = 9)
    public void userCantSignUpWithInvalidEmailDomainFormat1() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 3));
        loginPage.clickSignUpBtn();

      //  driver.navigate().refresh();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test(priority = 10)
    public void userCantSignUpWithInvalidEmailDomainFormat2() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 4, 3));
        loginPage.clickSignUpBtn();

        driver.navigate().refresh();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    //#TC-LI4
    @Test(priority = 11)
    public void userCantLogInWithoutEmail() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputPasswordField(excelReader.getStringData("SignUpForm", 1, 1));
        loginPage.clickLoginBtn();

        //driver.navigate().refresh();

        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");

    }

    //#TC-LI5
    @Test(priority = 12)
    public void userCantLogInWithoutPassword() {
        topBanner.clickOnSignUpBtn();

        driver.navigate().refresh();
        loginPage.inputEmailLogInField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickLoginBtn();

        driver.navigate().refresh();

        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");

    }

    //#TC-LI1
    @Test(priority = 13)
    public void userCanLogIn() throws InterruptedException {
     logIn();

        driver.navigate().refresh();

         Thread.sleep(2000);
        //Assertions
        //if logout button is available
        Assert.assertTrue(topBanner.logOutBtn.isDisplayed());
        //if delete account button is available
        Assert.assertTrue(topBanner.deleteAcountBtn.isDisplayed());
        //if our username is displayed
        Assert.assertTrue(topBanner.accountIcon.isDisplayed());
    }

    //#TC-DA1
    @Test(priority = 14)
    public void userCanDeleteAccount() {
        logIn();
        driver.navigate().refresh();
        topBanner.clickOnDeleteAccount();
        //assertacije
        //da li postoji tekst da je obrisan nalog
        Assert.assertTrue(deleteAccountPage.headerDeletedAccount.getText().equalsIgnoreCase("Account Deleted!"));
        //da li postoji continue dugme
        Assert.assertTrue(deleteAccountPage.continueBtn.isDisplayed());
        deleteAccountPage.clickContinueBtn();
        driver.navigate().refresh();

        //na homepagu da li postoji login dugme
        Assert.assertTrue(topBanner.signUpBtn.isDisplayed());

    }


    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
       driver.manage().deleteAllCookies();
       driver.quit();
    }

}
