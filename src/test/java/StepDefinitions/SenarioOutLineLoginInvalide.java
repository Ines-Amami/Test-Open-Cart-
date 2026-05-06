package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SenarioOutLineLoginInvalide {
    WebDriver driver;
    @Given("je suis sur le site OpenCart")
    public void je_suis_sur_le_site_open_cart() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
    }
    @When("je tape sur le bouton My account")
    public void je_tape_sur_le_bouton_my_account() {
        WebElement BtnAccount=driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]"));
        BtnAccount.click();
    }
    @When("je clique sur le bouton pour Logi")
    public void je_clique_sur_le_bouton_pour_logi() {
        WebElement BtnAccount=driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a"));
        BtnAccount.click();
    }
    @When("je tape {string}")
    public void je_tape(String addressmail) {
        WebElement Address=driver.findElement(By.id("input-email"));
        Address.sendKeys(addressmail);

    }
    @When("je saisie  {string}")
    public void je_saisie(String password) {
        WebElement Pwd=driver.findElement(By.id("input-password"));
        Pwd.sendKeys(password);
    }
    @When("jes cliques sur le boton login")
    public void jes_cliques_sur_le_boton_login() {
        WebElement BtnAccount=driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input"));
        BtnAccount.click();

    }
    @Then("Echecs de redirection vers la page home et afichage de message erreur")
    public void echecs_de_redirection_vers_la_page_home_et_afichage_de_message_erreur() {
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
