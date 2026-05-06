package StepDefinitions;

import PageFactory.AddToCartPage;
import PageFactory.LoginPage;
import PageFactory.RegisterPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.ArrayList;
import java.util.List;

public class AddToCart {
    WebDriver driver;
    RegisterPage Register;
    LoginPage Login;
    AddToCartPage AddToCart;
    @Given("je suis sur le site OPENCART")
    public void je_suis_sur_le_site_opencart() {
        driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
        Register=new RegisterPage(driver);
        Login=new LoginPage(driver);
        AddToCart=new AddToCartPage(driver);
    }
    @When("je clique sur le bouton My Accccount")
    public void jeCliqueSurLeBoutonMyAccccount() {
        Register.clickloginorregister();
    }

    @And("je cliques sur le bouton pour LOGIN")
    public void jeCliquesSurLeBoutonPourLOGIN() {
        Login.click_login();
    }

    @And("je saisies ADDRESS MAIL")
    public void jeSaisiesADDRESSMAIL() {
       Login.setEmail("in@gmail.com");
    }

    @And("je saisie le password")
    public void jeSaisieLePassword() {
        Login.setpassword("123456");
    }

    @And("je cliques sur le bouton logins")
    public void jeCliquesSurLeBoutonLogins() {
        Login.clickBtnLogin();
    }


    @And("je clique sur le bouton Camera")
    public void jeCliqueSurLeBoutonCamera() { AddToCart.clickBtnCamera();}
    @And("clique sur le bouton AddToCart")
    public void cliqueSurLeBoutonAddToCart() {
       AddToCart.clickAddToCart();
    }

    @And("je clique sur le bouton Cart")
    public void jeCliqueSurLeBoutonCart() {
        AddToCart.clickCart();
    }

    @And("Je saisi la quantite")
    public void jeSaisiLaQuantite() {
        AddToCart.setQuantite("2");
    }
    @And("je refresh la quantité")
    public void jeRefreshLaQuantité() {
        AddToCart.clickRefresh();
    }


    @Then("un produit est ajouté au panier")
    public void unProduitEstAjoutéAuPanier() {
        String pageContent = driver.findElement(By.tagName("html")).getText();
        List<String> motRecherche = new ArrayList<>();
        motRecherche.add("Success: You have modified your shopping cart!");
        for (String mot : motRecherche) {
            if (pageContent.contains(mot)) {
                System.out.println("le mot " + mot + "  existe sur la page");
            } else {
                System.out.println("le mot " + mot + "  n'existe sur la page");
            }
        }
    }



}
