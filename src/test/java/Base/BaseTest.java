package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;
    public TopBanner topBanner;
    public HomePage homePage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;
    public PaymentPage paymentPage;
    public ContactPage contactPage;
    public PaymentDonePage paymentDonePage;
    public ProductPage productPage;
    public ProductDetailPage productDetailPage;
    public AllProducts allProducts;
    public PopupElement popupElement;
    public LoginPage loginPage;
    public SignUpPage signUpPage;
    public AccountCreatedPage accountCreatedPage;
    public DeleteAccountPage deleteAccountPage;
    public ExcelReader excelReader;


    @BeforeClass
    public void setUp() throws IOException {
        //     WebDriverManager.chromedriver().setup();
        WebDriverManager.firefoxdriver().setup();
        excelReader = new ExcelReader(
                System.getProperty("user.dir")
                        + "/src/test/resources/SignUpData.xlsx"
        );

        //     driver=new ChromeDriver();
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.navigate().to("https://automationexercise.com/");

    }

    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }


    //@FindBy(id="dismiss-button-element")
    @FindBy(className = "continue-prompt-text")
    public WebElement googleAdCloseBtn;

    public void closeGoogleAd() {
        googleAdCloseBtn.click();
    }


}
