package Test;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ContactTest extends BaseTest {


    @BeforeMethod
    public void setUpPage() {

        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.navigate().to("https://automationexercise.com/");

        homePage = new HomePage();
        topBanner = new TopBanner();
        productDetailPage = new ProductDetailPage();
        allProducts = new AllProducts();
        popupElement = new PopupElement();
        contactPage = new ContactPage();


    }

    //#TC-RC1
    @Test
    public void userCanSubmitReviewProductDetailPage() throws InterruptedException {
        scrollToElement(allProducts.goToProductDetails1);
        allProducts.clickOnGoToProductDetails1();
        Thread.sleep(1000);
        scrollToElement(productDetailPage.contactFormName);
        Assert.assertTrue(productDetailPage.contactFormReview.getText().isBlank());

        productDetailPage.inputNameContactForm(excelReader.getStringData("Contact&Review", 1, 0));
        productDetailPage.inputEmailContactForm(excelReader.getStringData("Contact&Review", 1, 1));
        productDetailPage.inputReviewContactForm(excelReader.getStringData("Contact&Review", 1, 3));
        productDetailPage.clickContactFormButton();

        Assert.assertTrue(productDetailPage.contactSuccessMessage.isDisplayed());
        Assert.assertEquals(productDetailPage.contactSuccessMessage.getText(), "Thank you for your review.");

        Thread.sleep(1000);
        Assert.assertTrue(productDetailPage.contactFormReview.getText().isBlank());


    }


    //#TC-RC2
    @Test
    public void userCanSendMessageContactForm() {
        topBanner.clickOnContactUs();
        driver.navigate().refresh();
        Assert.assertTrue(contactPage.messageBox.getText().isBlank());
        contactPage.inputName(excelReader.getStringData("Contact&Review", 1, 0));
        contactPage.inputEmail(excelReader.getStringData("Contact&Review", 1, 1));
        contactPage.inputSubject(excelReader.getStringData("Contact&Review", 1, 2));
        contactPage.inputMessage(excelReader.getStringData("Contact&Review", 1, 3));
        contactPage.clickSubmitBtn();
        driver.switchTo().alert().accept();
        Assert.assertTrue(contactPage.contactSuccessMessage.isDisplayed());
        Assert.assertEquals(contactPage.contactSuccessMessage.getText(), "Success! Your details have been submitted successfully.");


    }


    //#TC-RC3
    @Test
    public void userCanSubscribe() {
        scrollToElement(homePage.subscribeForm);
        homePage.inputSubscribeEmail(excelReader.getStringData("Contact&Review", 1, 1));
        homePage.clickSubscribeBtn();
        Assert.assertTrue(homePage.subscribeSuccessMessage.isDisplayed());
        Assert.assertEquals(homePage.subscribeSuccessMessage.getText(), "You have been successfully subscribed!");

    }


    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.manage().deleteAllCookies();
        driver.quit();
    }


}
