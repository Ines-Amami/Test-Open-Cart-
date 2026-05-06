package StepDefinitions;

import PageFactory.RegisterPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Inscription {
    WebDriver driver;
    RegisterPage Register;
    @Given("je suis sur le Site Open Cart")
    public void je_suis_sur_le_site_open_cart() {
        driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
        Register=new RegisterPage(driver);

    }

    @When("je clique sur le bouton My Account")
    public void je_clique_sur_le_bouton_my_account() {
        Register.clickloginorregister();
    }

    @When("je clique sur le bouton Register")
    public void je_clique_sur_le_bouton_register() {
        Register.clickregister();
            }

    @When("je saisie First name")
    public void je_saisie_first_name() {
        Register.setFirstname("ines");
    }

    @When("je saisie Last name")
    public void je_saisie_last_name() {
        Register.setLastname("Amami");
    }

    @When("je saisie E-mail")
    public void je_saisie_e_mail() {
        Register.setEmail("in@gmail.com");
    }

    @When("je saisie Telephone")
    public void je_saisie_telephone() {
      Register.setTelephone("12345678");
    }

    @When("je saisie Password")
    public void je_saisie_password() {
        Register.setpasword("123456");
    }

    @When("je saisie Password Confirm")
    public void je_saisie_password_confirm() {
        Register.setConfirm("123456");
    }

    @When("je clique sur le bouton subscribe")
    public void je_clique_sur_le_bouton_subscribe() {
        Register.clicksubscribe();
    }

    @When("je clique sur le bouton policy privacy")
    public void je_clique_sur_le_bouton_policy_privacy() {
        Register.clickPolicy();
    }

    @When("je clique sur le bouton Continue")
    public void je_clique_sur_le_bouton_continue1() {
        Register.clickBtnContinu();
    }

    @Then("je redirige vers la page home")
    public void je_redirige_vers_la_page_home() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://awesomeqa.com/ui/index.php?route=account/success";
        if (Resultatobtenu.equals(Resultatattendu)){
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }
        Register.clickbtnFinal();
    }
}
