package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginDataDriven {
    WebDriver driver;
    @Given("je suis sur le suites OpenCart")
    public void je_suis_sur_le_suite_open_cart() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
    }
    @When("je clique sur le bouton My account")
    public void je_clique_sur_le_bouton_my_account() {
        WebElement BtnAccount=driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]"));
        BtnAccount.click();
    }
    @When("je clique sur le bouton pour login")
    public void je_clique_sur_le_bouton_pour_login() {
        WebElement BtnAccount=driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a"));
        BtnAccount.click();
    }
    @When("je saisie E-Mail Address {string}")
    public void je_saisie_e_mail_address(String Mail) {
        WebElement Address=driver.findElement(By.id("input-email"));
        Address.sendKeys(Mail);

    }
    @When("je saisie la password {string}")
    public void je_saisie_la_password(String Password) {
        WebElement Pwd=driver.findElement(By.id("input-password"));
        Pwd.sendKeys(Password);
    }
    @When("je clique sur le btn login")
    public void je_clique_sur_le_btn_login() {
        WebElement BtnAccount=driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input"));
        BtnAccount.click();
    }
    @Then("je rediriges ver la page home")
    public void je_rediriges_ver_la_page_home() {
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
