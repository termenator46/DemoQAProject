package Netflix;

import com.demoqa.core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends BasePage {
    public Loginpage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[name='userLoginId']")
    WebElement Login;
    @FindBy(xpath = "//button[@aria-label='Close']")
    WebElement CloseCociks;
    @FindBy(xpath = "//input[@data-uia='field-password']")
    WebElement pasword;
    @FindBy(xpath = "//button[normalize-space(text())='Sign In']")
    WebElement Singin;


    public Loginpage password(String password) {
        type(pasword, password);
        return this;
    }

    public Loginpage email(String email) {
        type(Login, email);
        return this;
    }



    public Loginpage cookie() {
        pause(500);
        click(CloseCociks);
        return this;
    }

    public Loginpage Sing() {
        click(Singin);
        return this;
    }


    public Loginpage Verifiemail() {
        Assertions.assertTrue(isElementVisible(Login));
        return this;
    }

    public Loginpage Verifipassword() {
        Assertions.assertTrue(isElementVisible(pasword));
        return this;
    }
    public Loginpage VerifiSingin(){
        Assertions.assertTrue(isElementVisible(Singin));
        return this;
    }}








    

