package StepDefinitions;

import PageFactory.AddToCartPage;
import PageFactory.CheckOutPage;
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
import org.openqa.selenium.support.ui.Select;

public class CheckOut {
    WebDriver driver;
    RegisterPage Register;
    LoginPage Login;
    AddToCartPage AddToCart;
    CheckOutPage CheckOut;
    @Given("Je me rend sur le site OpenCart")
    public void je_me_rend_sur_le_site_open_cart() {
        driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
        Register=new RegisterPage(driver);
        Login=new LoginPage(driver);
        AddToCart=new AddToCartPage(driver);
        CheckOut=new CheckOutPage(driver);
    }

    @When("je cliquer sur le bouton My Acccount")
    public void jeCliquerSurLeBoutonMyAcccount() {
        Register.clickloginorregister();
    }

    @And("je Cliquer sur le bouton pour Login")
    public void jeCliquerSurLeBoutonPourLogin() {
        Login.click_login();
    }

    @And("Je saisier l'Address")
    public void jeSaisierLAddress() {
        Login.setEmail("in@gmail.com");
    }

    @And("Je saisi le password")
    public void jeSaisiLePassword() {
        Login.setpassword("123456");
    }

    @And("Je clique sur le boutons login")
    public void jeCliqueSurLeBoutonsLogin() {
        Login.clickBtnLogin();
    }

    @And("Je clique sur les bouton Camera")
    public void jeCliqueSurLesBoutonCamera() {
        AddToCart.clickBtnCamera();
    }

    @And("Je clique sur le bouton AddTOCart du Nikon D")
    public void jeCliqueSurLeBoutonAddTOCartDuNikonD() {
       AddToCart.clickAddToCart();
    }

    @And("je clique sur le boutons Cart")
    public void jeCliqueSurLeBoutonsCart() {
        AddToCart.clickCart();
    }

    @And("Je saisie la quantit")
    public void jeSaisieLaQuantit() {
        AddToCart.setQuantite("2");
    }

    @And("je refreshe le quantité")
    public void jeRefreshLeQuantity() {
        AddToCart.clickRefresh();
    }

    @And("Je clique  sur le bouton Checkout")
    public void jeCliqueSurLeBoutonCheckout() {
        CheckOut.clickBtnCheckOut();
    }

    @And("Je rempli le Firstname")
    public void jeRempliLeFirstname() {
        CheckOut.setFirstname("ines");
    }

    @And("je saisie le Lastname")
    public void jeSaisieLeLastname() {
        CheckOut.setLastname("amami");
    }

    @And("je saisier l'address1")
    public void jeSaisieLAddress() {
        CheckOut.setaddress("Sfax");
    }

    @And("je saisie le city")
    public void jeSaisieLeCity() {
        CheckOut.setCity("Sfax");
    }

    @And("je saisie le PostCode")
    public void jeSaisieLePostCode() {
        CheckOut.setPostcode("3062");
    }

    @And("je saisie le Country")
    public void jeSaisieLeCountry() {
        CheckOut.setCountry("Tunisia");
    }

    @And("je saisier le Region")
    public void jeSaisierLeRegion() {
        CheckOut.setRegion("Sfax");
    }

    @And("je clique sur le bouton continue step2")
    public void jeCliqueSurLeBoutonContinueStep2() {
        CheckOut.clickBtnPayment();
    }
    @And("je clique sur le bouton continue step3")
    public void jeCliqueSurLeBoutonContinueStep3() {
        CheckOut.clickBtnShipping();
    }
    @And("je clique sur le bouton continue step4")
    public void jeCliqueSurLeBoutonContinueStep4() {
        CheckOut.clickBtnShippingMethod();
    }
    @And("je cliquer sur le bouton Terms & Conditions")
    public void jeCliquerSurLeBoutonTermsConditions() {
        CheckOut.clickBtnTermsConditions();
    }

    @And("je cliquer sur le bouton continu step5")
    public void jeCliquerSurLeBoutonContinuStep() {
        CheckOut.clickBtnPaymentMethod();
    }

    @And("je cliquer sur le bouton Confirm Order")
    public void jeCliquerSurLeBoutonConfirmOrder() {
        CheckOut.clickBtnConfirm();
    }

    @And("je cliquer sur le bouton BackHome")
    public void jeCliquerSurLeBoutonBackHome() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://awesomeqa.com/ui/index.php?route=checkout/success";
        if (Resultatobtenu.equals(Resultatattendu)){
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }

        CheckOut.clickPaymentSuccess();
    }

    @Then("Je retourner vers la page du produit")
    public void jeRetournerVersLaPageDuProduit() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://awesomeqa.com/ui/index.php?route=common/home";
        if (Resultatobtenu.equals(Resultatattendu)){
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }
    }
}
