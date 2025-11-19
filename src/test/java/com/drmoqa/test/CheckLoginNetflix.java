package com.drmoqa.test;

import Netflix.LandingPage;
import Netflix.Loginpage;
import Netflix.RegisterPage;
import com.drmoqa.core.TestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CheckLoginNetflix extends TestBase {
    Loginpage loginpage;
    RegisterPage singupPage;
    LandingPage landingPage;


    @BeforeEach
    public void precondushon() {
        loginpage = new Loginpage(driver);
        singupPage = new RegisterPage(driver);
        landingPage = new LandingPage(driver);

    }

    @Test
    @DisplayName("Verefi Singin")
    public void VerifiCokis() {
        loginpage.cookie();
        loginpage.email("test456@gmail.com");
        loginpage.Verifiemail();
        loginpage.password("654646456456");
        loginpage.Verifipassword();
        loginpage.Sing();
        loginpage.VerifiSingin();


    }

    @Test
    @DisplayName("Verfi Singup")
    public void Singuppage() {
        loginpage.cookie();
//        singupPage.CloseCokis();
        landingPage.VerefiClikcOnSingUp("Sign up now");
        landingPage.ClickSingup();
    }

    @Test
    @DisplayName("Registrashon Netflix")
    public void typeemail() {
        loginpage.cookie();
        landingPage.VerefiClikcOnSingUp("Sign up now");
        landingPage.ClickSingup();
        singupPage.fillEmailOnce();
        singupPage.VerifiClickGet_Stardet("Get Started");
        singupPage.GetStarted();
        singupPage.VerifiClickNext("Next");
        singupPage.Finishseting();
        singupPage.Createmail();
        singupPage.verifiemail();
        singupPage.enter_the_Paasword();
        singupPage.verifiPassword();
        singupPage.ClicktotheNewpage();
        singupPage.verifiNewPage("Next");

    }

}
