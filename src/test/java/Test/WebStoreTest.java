package Test;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.Cookie;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebStoreTest extends BaseTest {



    String homepageURL = "https://automationexercise.com/";
    String cartURL = "https://automationexercise.com/view_cart";
    String checkoutURL = "https://automationexercise.com/checkout";
    String paymentURL = "https://automationexercise.com/payment";
    String paymentDoneURL = "https://automationexercise.com/payment_done";

    @BeforeMethod
    public void setUpPage() {

        homePage = new HomePage();
        topBanner = new TopBanner();
        loginPage = new LoginPage();
        signUpPage = new SignUpPage();
        accountCreatedPage = new AccountCreatedPage();
        deleteAccountPage = new DeleteAccountPage();
        cartPage = new CartPage();
        checkoutPage = new CheckoutPage();
        paymentPage = new PaymentPage();
        paymentDonePage = new PaymentDonePage();
        productPage = new ProductPage();
        productDetailPage = new ProductDetailPage();


    }

    //access the cart page from the banner
    public void goToCartFromBanner() {
        topBanner.clickOnCartIcon();
    }

    //login
    public void logIn() {
        topBanner.clickOnSignUpBtn();
        loginPage.inputEmailLogInField(excelReader.getStringData("LoginFormSignUp", 2, 1));
        loginPage.inputPasswordField(excelReader.getStringData("SignUpForm", 1, 1));
        loginPage.clickLoginBtn();
    }

    //Verify that user can access the cart page from the banner
    @Test
    public void userCanAccessTheCartFromBanner() {
        goToCartFromBanner();
        driver.navigate().refresh();
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());

    }

    //Verify that logged out user can add item to cart from homepage
    @Test
    public void userCanAddItemToCartWhileLoggedOut() throws InterruptedException {

        homePage.clickOnAddToCartBtn1();
        homePage.clickOnPopupViewCartBtn();
        driver.navigate().refresh();
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());
        Assert.assertFalse(cartPage.allProductNamesCart.get(0).getText().isBlank());


    }


    //Verify that logged in user can add item to cart form homepage
    @Test
    public void userCanAddItemToCartWhileLoggedIn() {
        logIn();
        homePage.clickOnAddToCartBtn1();
        homePage.clickOnPopupViewCartBtn();
        driver.navigate().refresh();
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());
        Assert.assertFalse(cartPage.allProductNamesCart.get(0).getText().isBlank());
    }

    //Verify that user can add item to cart from product details page
    @Test
    public void userCanAddItemToCartFromProductDetailsPage() throws InterruptedException {
        scrollToElement(homePage.goToProductDetails1);
        homePage.clickOnGoToProductDetails1();
        Thread.sleep(1000);
        productDetailPage.clickOnAddTOCartBtn();
        Thread.sleep(5000);
        productDetailPage.clickOnPopupViewCartBtn();
        driver.navigate().refresh();
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());
        Assert.assertFalse(cartPage.allProductNamesCart.get(0).getText().isBlank());
    }


    //Verify that user can add item to cart from products page
    @Test
public void userCanAddItemFromProductsPage() throws InterruptedException {
        topBanner.clickOnProductsBtn();
        Thread.sleep(2000);

        driver.navigate().refresh();
        scrollToElement(homePage.addToCartBtn1);
        homePage.clickOnAddToCartBtn1();
        homePage.clickOnPopupViewCartBtn();

        driver.navigate().refresh();
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());
        Assert.assertFalse(cartPage.allProductNamesCart.get(0).getText().isBlank());
    }


    //Verify that user can remove items from cart from the cart page
    @Test
    public void userCanRemoveItemFromCart(){
        scrollToElement(homePage.addToCartBtn1);
        homePage.clickOnAddToCartBtn1();
        homePage.clickOnPopupViewCartBtn();
        driver.navigate().refresh();
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());
        Assert.assertFalse(cartPage.allProductNamesCart.get(0).getText().isBlank());
        while(cartPage.productTable.isDisplayed()){
            cartPage.clickOnDeleteBtn();
        }
        Assert.assertTrue(cartPage.cartIsEmptyText.getText().contains("Cart is empty!"));



    }
    //Verify that logged out user cannot proceed to check out form cart page
    @Test
    public void UserCannotProceedToCheckoutWhileLoggedOut(){
        scrollToElement(homePage.addToCartBtn1);
        homePage.clickOnAddToCartBtn1();
        homePage.clickOnPopupViewCartBtn();
        driver.navigate().refresh();
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());
        Assert.assertFalse(cartPage.allProductNamesCart.get(0).getText().isBlank());
        cartPage.clickOnProceesToCheckoutBtn();
        driver.navigate().refresh();

        Assert.assertTrue(cartPage.popupBody.isDisplayed());
        Assert.assertTrue(cartPage.popupRegisterLoginBtn.isDisplayed());
        Assert.assertTrue(cartPage.popupContinueToCartBtn.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), cartURL);

        cartPage.clickOnPopupContinueToCartBtn();
        driver.navigate().refresh();

    }


    //Verify that logged in user can purchase an item
    @Test
    public void userCanPurchaseAnItemWhileLoggedIn() throws InterruptedException {
        logIn();
        driver.navigate().refresh();
        scrollToElement(homePage.addToCartBtn1);
        homePage.clickOnAddToCartBtn1();
        homePage.clickOnPopupViewCartBtn();
        driver.navigate().refresh();

        Assert.assertEquals(driver.getCurrentUrl(), cartURL);
        Assert.assertTrue(cartPage.shoppingCartNavIcon.isDisplayed());
        Assert.assertFalse(cartPage.allProductNamesCart.get(0).getText().isBlank());

        cartPage.clickOnProceesToCheckoutBtn();

        Thread.sleep(1000);
        driver.navigate().refresh();

        Assert.assertEquals(driver.getCurrentUrl(), checkoutURL);
        Assert.assertTrue(checkoutPage.checkoutNavIcon.isDisplayed());
        Assert.assertTrue(checkoutPage.addressDeliveryBox.isDisplayed());
        Assert.assertTrue(checkoutPage.addressBillingBox.isDisplayed());
        Assert.assertFalse(checkoutPage.cartInformation.getText().isBlank());


        scrollToElement(checkoutPage.placeOrderBtn);
        checkoutPage.clickOnPlaceOrder();
        driver.navigate().refresh();

        Thread.sleep(3000);

        Assert.assertEquals(driver.getCurrentUrl(), paymentURL);
        Assert.assertTrue(paymentPage.paymentNavIcon.isDisplayed());
        Assert.assertTrue(paymentPage.nameOnCardBox.isDisplayed());
        Assert.assertTrue(paymentPage.payBtn.isEnabled());

        paymentPage.inputNameOnCard("Jane Smith");
        paymentPage.inputCardNumber("123345567");
        paymentPage.inputCVC("123");
        paymentPage.inputMonth("02");
        paymentPage.inputYear("2027");
        paymentPage.clickOnPayBtn();

        Thread.sleep(2000);
        driver.navigate().refresh();

        Assert.assertTrue(driver.getCurrentUrl().contains(paymentDoneURL));
        Assert.assertTrue(paymentDonePage.orderPlacedTitle.isDisplayed());
        Assert.assertTrue(paymentDonePage.downloadInvoiceBtn.isDisplayed());
        Assert.assertTrue(paymentDonePage.continueBtn.isDisplayed());

        paymentDonePage.clickOnContinueBtn();
        driver.navigate().refresh();

        Thread.sleep(2000);
        Assert.assertEquals(driver.getCurrentUrl(), homepageURL);



    }







@AfterTest
public void tearDown() throws InterruptedException {
    Thread.sleep(3000);
    driver.manage().deleteAllCookies();
    driver.quit();
}

}
