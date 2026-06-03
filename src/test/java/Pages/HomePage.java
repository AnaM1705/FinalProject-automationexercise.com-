package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v145.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.xml.sax.Locator;

import java.util.List;

public class HomePage extends BaseTest {
    public HomePage() {
        PageFactory.initElements(driver, this);
    }


   @FindBy(className = "single-products")
    public List<WebElement> productList;

    @FindBy(css = ".btn.btn-default.add-to-cart")
    public List<WebElement> addToCartBtnsList;


@FindBy(css=".productinfo.text-center")
public WebElement productInfo;


@FindBy(id="susbscribe_email")
public WebElement subscribeForm;

@FindBy(id="subscribe")
public WebElement subscribeBtn;

@FindBy(css = ".alert-success.alert")
public WebElement subscribeSuccessMessage;


public void getInfoProducts(){
        for(int i =0; i<productList.size(); i++){
            System.out.println("***** " + i + " ******");
            System.out.println(productList.get(i).getText());
            System.out.println(productList.get(i).getTagName());
            System.out.println(productList.get(i).getLocation());

        }
}

public void inputSubscribeEmail(String email){
    subscribeForm.clear();
    subscribeForm.sendKeys(email);
}

public void clickSubscribeBtn(){
    subscribeBtn.click();
}

}
