package StepDefinitions;

import PageFactory.LoginPage;
import PageFactory.RegisterPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
    WebDriver driver;
    RegisterPage Register;
    LoginPage Login;
    @Given("je suis sur Site Open Cart")
    public void je_suis_sur_site_open_cart() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
        Register=new RegisterPage(driver);
        Login=new LoginPage(driver);
    }
    @When("je clique sur le bouton My acccount")
    public void je_clique_sur_le_bouton_my_acccount() {
        Register.clickloginorregister();
    }
    @And("je clique sur le bouton pour Login")
    public void je_clique_sur_le_bouton_pour_login() {
        Login.click_login();
    }
    @And("je saisie E-Mail Address")
    public void je_saisie_e_mail_address() {
       Login.setEmail("in@gmail.com");
    }

    @And("je saisie la password")
    public void je_saisie_la_password() {
        Login.setpassword("123456");
    }
    @And("je clique sur le bouton login")
    public void je_clique_sur_le_bouton_login() {
        Login.clickBtnLogin();
    }
    @Then("je redirig ver la page home")
    public void je_redirig_ver_la_page_home() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://awesomeqa.com/ui/index.php?route=account/account";
        if (Resultatobtenu.equals(Resultatattendu)){
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }

    }
}
