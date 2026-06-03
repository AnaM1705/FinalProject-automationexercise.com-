package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static Base.BaseTest.driver;

public class CartPage {

    public CartPage(){
        PageFactory.initElements(driver, this);
    }

@FindBy(className = "active")
    public WebElement shoppingCartNavIcon;

@FindBy(id="cart_info_table")
    public WebElement productTable;

@FindBy(className = "cart_description")
    public List<WebElement> allProductNamesCart;

@FindBy(className = "cart_quantity")
public List<WebElement> allProductQuantitiesCart;

@FindBy(className = "cart_quantity_delete")
public WebElement deleteBtn;

@FindBy(id="empty_cart")
public WebElement cartIsEmptyText;
//

@FindBy(css = ".btn.btn-default.check_out")
public WebElement proceedToCheckoutBtn;








    public void clickProductByName(String name) {
        for (int i = 0; i < allProductNamesCart.size(); i++) {
            if (allProductNamesCart.get(i).getText().equals(name)) {
                allProductNamesCart.get(i).click();
                break;
            }
        }
    }

    public void clickOnDeleteBtn(){
        deleteBtn.click();
    }


    public void clickOnProceesToCheckoutBtn(){
        proceedToCheckoutBtn.click();
    }




}