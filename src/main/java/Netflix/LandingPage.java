package Netflix;

import com.demoqa.core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage extends BasePage {
    public LandingPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//a[normalize-space(text())='Sign up now.']")
    WebElement Sing_up_Now;
    @FindBy(xpath = "//button[@aria-label='Close']")
    WebElement CloseCociks;
    public LandingPage CloseCokis() {
        pause(500);
        click(CloseCociks);
        return this;
    }
    public RegisterPage ClickSingup() {
        click(Sing_up_Now);
        return new RegisterPage(driver);
    }
    public LandingPage VerefiClikcOnSingUp(String text) {
        Assertions.assertTrue(isContainsText(text, Sing_up_Now));
        return this;
    }

}