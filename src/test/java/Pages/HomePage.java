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

    @FindBy(className = "modal-body")
    public WebElement popupBody;

    @FindBy(css=".btn.btn-success.close-modal.btn-block")
    public WebElement popupContinueShoppingBtn;

  @FindBy(linkText = "View Cart")
  public WebElement popupViewCartBtn;

@FindBy(css="a[data-product-id='1']")
public WebElement addToCartBtn1;

@FindBy(css="a[href='/product_details/1']")
public WebElement goToProductDetails1;

@FindBy(css=".productinfo.text-center")
public WebElement productInfo;


    public void clickOnAddToCartBtn1(){
        addToCartBtn1.click();
    }

    public void clickOnGoToProductDetails1(){
        goToProductDetails1.click();
    }

public void clickOnPopupViewCartBtn(){
    popupViewCartBtn.click();
}

    public void clickOnPopupContinueShoppingBtn(){
        popupContinueShoppingBtn.click();
    }


public void getInfoProducts(){
        for(int i =0; i<productList.size(); i++){
            System.out.println("***** " + i + " ******");
            System.out.println(productList.get(i).getText());
            System.out.println(productList.get(i).getTagName());
            System.out.println(productList.get(i).getLocation());

        }
}

}
