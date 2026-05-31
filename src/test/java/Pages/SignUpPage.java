package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static Base.BaseTest.driver;

public class SignUpPage {

    public SignUpPage(){
        PageFactory.initElements(driver, this);
    }

    //@FindBy(id="id_gender1") javlja se 2 puta
    @FindBy(id="uniform-id_gender1")
    public WebElement genderMr;

    @FindBy(id="uniform-id_gender2") //ili id_gender2
    public WebElement genderMrs;

    @FindBy(id="name")
    public WebElement fullName;



    @FindBy(id="email")
    public WebElement email;

    @FindBy(id="password")
    public WebElement password;

    @FindBy(id="days")
    public List<WebElement> dayList;

    @FindBy(id="uniform-months")
    public List<WebElement> monthList;

    @FindBy(id="uniform-years")
    public List<WebElement> yearList;

    @FindBy(id="newsletter")
    public WebElement newsletterCheckbox;

     @FindBy(id="optin")
    public WebElement offersCheckbox;

    @FindBy(id="first_name")
    public WebElement firstName;

    @FindBy(id="last_name")
    public WebElement lastName;

    @FindBy(id="company")
    public WebElement company;

    @FindBy(id="address1")
    public WebElement address;

    @FindBy(id="address2")
    public WebElement address2;

    @FindBy(id="country")
    public List<WebElement> countryList;

    @FindBy(id="state")
    public WebElement state;

    @FindBy(id="city")
    public WebElement city;

    @FindBy(id="zipcode")
    public WebElement zipcode;

    @FindBy(id="mobile_number")
    public WebElement mobileNumber;

    @FindBy(css="button[data-qa='create-account']")
    public WebElement createAccountBtn;




    //*********methods
public void clickMrBtn(){
    genderMr.click();
    }

public void clickMrsBtn(){
    genderMrs.click();
    }

    public void inputFullName(String fullUsersName){
        fullName.clear();
        fullName.sendKeys(fullUsersName);
    }


    public void inputEmail(String userEmail){
        email.clear();
        email.sendKeys(userEmail);
    }


    public void inputPassword(String userPassword){
        password.clear();
        password.sendKeys(userPassword);
    }

    public void selectDay(String userDay){//proveri da li je potrebna scroll metoda
        for(int i = 0; i< dayList.size(); i++){
            if(dayList.get(i).getText().equals(userDay)){
                dayList.get(i).click();
                break;
            }
        }
    }


    public void selectMonth(String userMonth){//proveri da li je potrebna scroll metoda
        for(int i = 0; i< monthList.size(); i++){
            if(monthList.get(i).getText().equals(userMonth)){
                monthList.get(i).click();
                break;
            }
        }
    }


    public void selectYear(String userYear){//proveri da li je potrebna scroll metoda
        for(int i = 0; i< yearList.size(); i++){
            if(yearList.get(i).getText().equals(userYear)){
                yearList.get(i).click();
                break;
            }
        }
    }

    public void selectNewsletter(){
        newsletterCheckbox.click();
    }

    public void selectOffers(){
        offersCheckbox.click();
    }

    public void inputFirstName(String userFirstName){
        firstName.clear();
        firstName.sendKeys(userFirstName);
    }

    public void inputLastName(String userLastName){
        lastName.clear();
        lastName.sendKeys(userLastName);
    }

    public void inputCompany(String userCompany){
        company.clear();
        company.sendKeys(userCompany);
    }

    public void inputAddress1(String userAddress1){
        address.clear();
        address.sendKeys(userAddress1);
    }


    public void inputAddress2(String userAddress2){
        address2.clear();
        address2.sendKeys(userAddress2);
    }

    public void selectCountry(String userCountry){//proveri da li je potrebna scroll metoda
        for(int i = 0; i< countryList.size(); i++){
            if(countryList.get(i).getText().equals(userCountry)){
                countryList.get(i).click();
                break;
            }
        }
    }


    public void inputState(String userState){
        state.clear();
        state.sendKeys(userState);
    }

    public void inputCity(String userCity){
        city.clear();
        city.sendKeys(userCity);
    }

    public void inputZipcode(String userZipcode){
        zipcode.clear();
        zipcode.sendKeys(userZipcode);
    }


    public void inputMobileNumber(String userMobileNumber){
        mobileNumber.clear();
        mobileNumber.sendKeys(userMobileNumber);
    }

    public void clickCreateAccountBtn(){
        createAccountBtn.click();
    }

}

    /*public void clickOnSidebar(String buttonName){
        for(int i =0; i<getSidebarOptions.size(); i++){
            scrollToElement(getSidebarOptions.get(i)); //skrolujemo do elementa
            if(getSidebarOptions.get(i).getText().equals(buttonName)){
                getSidebarOptions.get(i).click();
                break; //trazimo web element pod imenom cardName, kada ga nadjes klikni na njega i izadji iz petlje
            }
        }}*/