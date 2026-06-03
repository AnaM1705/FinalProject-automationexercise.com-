package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage extends BaseTest {

    public ContactPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(css="input[data-qa='name']")
    public WebElement nameBox;

 @FindBy(css="input[data-qa='email']")
    public WebElement emailBox;

 @FindBy(css="input[data-qa='subject']")
    public WebElement subjectBox;

 @FindBy(css="textarea[data-qa='message']")
    public WebElement messageBox;

  @FindBy(css="input[data-qa='submit-button']")
    public WebElement submitBtn;

  @FindBy(css=".status.alert.alert-success")
  public WebElement contactSuccessMessage;

  //-------------------

  public void inputName(String name){
      nameBox.clear();
      nameBox.sendKeys(name);
  }

  public void inputEmail(String email){
      emailBox.clear();
      emailBox.sendKeys(email);
  }

  public void inputSubject(String subject){
      subjectBox.clear();
      subjectBox.sendKeys(subject);
  }

  public void inputMessage(String message){
      messageBox.clear();
      messageBox.sendKeys(message);
  }

  public void clickSubmitBtn(){
      submitBtn.click();
  }



}
