package Netflix;

import com.demoqa.core.BasePage;
import com.demoqa.core.utils.ConfigReader;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {
    public RegisterPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(css = "input[type='email']")
    WebElement EmailField;
    @FindBy(xpath = "(//div[@data-hasmessage='false']//button)[1]")
    WebElement Sumbit;
    @FindBy(xpath = "//input[@data-uia='field-password']")
    WebElement Enter_your_Paswword;
    @FindBy(xpath = "//button[@data-uia='cta-continue-registration']")
    WebElement continue_registration;
    @FindBy(xpath = "//input[@data-uia='field-email']")
    WebElement PutEmail;
     @FindBy(xpath = "//button[normalize-space(text())='Next']")
     WebElement Click_next;


    public RegisterPage fillEmailOnce() {
        String mail = ConfigReader.get("email");
        type(EmailField, mail);
        Createmail();
        GetStarted();
        return this;
    }

    public RegisterPage GetStarted() {
        click(Sumbit);
        return new RegisterPage(driver);
    }

    public RegisterPage VerifiClickGet_Stardet(String text) {
        Assertions.assertTrue(isContainsText(text, Sumbit));
        return this;
    }



    public RegisterPage VerifiClickNext(String text) {
        pause(500);
        Assertions.assertTrue(isContainsText(text, continue_registration));
        return this;
    }


    public RegisterPage enter_the_Paasword() {
        String password = ConfigReader.get("password");
        type(Enter_your_Paswword, password);
        return this;
    }


    public RegisterPage Finishseting() {
        pause(500);
        click(continue_registration);
        return this;
    }

    public RegisterPage Createmail() {
        click(PutEmail);
        return this;
    }

    public RegisterPage ClicktotheNewpage() {
        click(Click_next);
        return this;
    }
    public  RegisterPage  verifiNewPage(String text){
        Assertions.assertTrue(isContainsText(text,Click_next));
        return this;
    }

    public RegisterPage verifiemail() {
        pause(500);
        String emailValue = EmailField.getAttribute("value");
        Assertions.assertTrue(emailValue != null && !emailValue.isEmpty(), "Email field is empty or null!");
        return this;
    }

    public RegisterPage verifiPassword() {
        String paswordValue = Enter_your_Paswword.getAttribute("value");
        Assertions.assertTrue(paswordValue != null && !paswordValue.isEmpty(), "Password field is emty or null!");
        return this;

    }
}



