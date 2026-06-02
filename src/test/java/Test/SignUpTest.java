package Test;

import Base.BaseTest;
import Pages.*;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {


    String test = "test";


    @BeforeMethod
    public void setUpPage() {
  /*  driver=new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    driver.manage().window().maximize();
    driver.navigate().to("https://automationexercise.com/");*/
        //   ChromeOptions options = new ChromeOptions();
        //  options.addArguments("--guest");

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



    @Test(priority = 1)
    public void userCanSignUp() throws InterruptedException {

        signUp();


        //asertacije
        //if url is "/account_created"
        Thread.sleep(2000);
        // driver.switchTo().alert().accept();
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/account_created");
        //if page displays "Account created" message
        //  System.out.println(accountCreatedPage.accountCreatedTitle.getText());
        Assert.assertTrue(accountCreatedPage.accountCreatedTitle.getText().equalsIgnoreCase("Account Created!"));
        //if "continue" button is enabled
        Assert.assertTrue(accountCreatedPage.continueBtn.isDisplayed());


        //    if(driver.getCurrentUrl().equals("https://automationexercise.com/account_created#google_vignette")){
        //      accountCreatedPage.clickOnDismissPopupBtn();
        //   }

   /*     try{
            accountCreatedPage.clickOnDismissPopupBtn();
        }catch (Exception e){
            e.printStackTrace();
        }

        //go to the next page

       */
        Thread.sleep(2000);
 /*          if(driver.getCurrentUrl().equals("https://automationexercise.com/account_created#google_vignette")){
             accountCreatedPage.clickOnDismissPopupBtn();
           }*/
        accountCreatedPage.clickContinueBtn();

 /*         if(driver.getCurrentUrl().equals("https://automationexercise.com/account_created#google_vignette")){
             accountCreatedPage.clickOnDismissPopupBtn();
           }*/


        /*
        try{
            accountCreatedPage.clickOnDismissPopupBtn();
        }catch (Exception e){
            e.printStackTrace();
        }*/

        Thread.sleep(2000);
        //Assertions
        //if logout button is available
        Assert.assertTrue(topBanner.logOutBtn.isDisplayed());

        //if delete account button is available
        Assert.assertTrue(topBanner.deleteAcountBtn.isDisplayed());
        //if our username is displayed
        // System.out.println(topBanner.accountIcon.getText());
        Assert.assertTrue(topBanner.accountIcon.isDisplayed());
//        Assert.assertEquals(topBanner.accountIcon.getText(), excelReader.getStringData("LoginFormSignUp", 1,1));
//        Assert.assertEquals(topBanner.accountIcon.getText(), excelReader.getStringData("LoginFormSignUp", 1,1));


        //

    }

    @Test(priority = 2)
    public void userCanLogOut() throws InterruptedException {
      logOut();

        Thread.sleep(2000);
        Assert.assertTrue(topBanner.signUpBtn.isDisplayed());
    }


    @Test
    public void userCantCreateANewProfileWithExistingEmail() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickSignUpBtn();

        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertNotEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test
    public void userCantSignUpWithoutName() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickSignUpBtn();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test
    public void userCantSignUpWithoutEmail() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.clickSignUpBtn();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test
    public void userCantSignUpWithInvalidNameFormat() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 2));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickSignUpBtn();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test
    public void userCantSignUpWithInvalidEmailFormat1() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 4, 3));
        loginPage.clickSignUpBtn();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test
    public void userCantSignUpWithInvalidEmailFormat2() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 1, 3));
        loginPage.clickSignUpBtn();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test
    public void userCantSignUpWithInvalidEmailDomainFormat1() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 2, 3));
        loginPage.clickSignUpBtn();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }

    @Test
    public void userCantSignUpWithInvalidEmailDomainFormat2() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputNameField(excelReader.getStringData("LoginFormSignUp", 1, 1));
        loginPage.inputEmailSignUpField(excelReader.getStringData("LoginFormSignUp", 4, 3));
        loginPage.clickSignUpBtn();
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");
    }


    @Test(priority = 3)
    public void userCantLogInWithoutEmail() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputPasswordField(excelReader.getStringData("SignUpForm", 1, 1));
        loginPage.clickLoginBtn();
        //asertacije
        //onaj popup kako?
        //continue button jos posotji
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        //url je i dalje isti
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");

    }

    @Test(priority = 4)
    public void userCantLogInWithoutPassword() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputEmailLogInField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.clickLoginBtn();
        //asertacije
        //onaj popup kako?
        //continue button jos posotji
        Assert.assertTrue(loginPage.loginBtn.isDisplayed());
        Assert.assertTrue(loginPage.signUpBtn.isDisplayed());
        //url je i dalje isti
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/login");

    }

    @Test(priority = 5)
    public void userCanLogIn() throws InterruptedException {
     logIn();

        //asertacije
        Thread.sleep(2000);
        //Assertions
        //if logout button is available
        Assert.assertTrue(topBanner.logOutBtn.isDisplayed());
        //if delete account button is available
        Assert.assertTrue(topBanner.deleteAcountBtn.isDisplayed());
        //if our username is displayed
        Assert.assertTrue(topBanner.accountIcon.isDisplayed());
    }


    @Test(priority = 6)
    public void userCanDeleteAccount() {
        topBanner.clickOnDeleteAccount();

        //assertacije
        //da li postoji tekst da je obrisan nalog
        // System.out.println(deleteAccountPage.headerDeletedAccount.getText());
        Assert.assertTrue(deleteAccountPage.headerDeletedAccount.getText().equalsIgnoreCase("Account Deleted!"));
        //da li postoji continue dugme
        Assert.assertTrue(deleteAccountPage.continueBtn.isDisplayed());
        deleteAccountPage.clickContinueBtn();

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
