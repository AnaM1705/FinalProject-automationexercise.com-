package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Base.BaseTest.driver;

public class ProductPage {
    public ProductPage(){
        PageFactory.initElements(driver, this);
    }

}
