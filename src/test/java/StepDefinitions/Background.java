package StepDefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Background {
    WebDriver driver;


    @Given("Je suis Sur le Site OpenCart")
    public void je_suis_sur_le_site_open_cart() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://awesomeqa.com/ui/index.php?route=common/home");
    }

    @When("Je clique Sur le Bouton My Account")
    public void jeCliqueSurLeBoutonMyAccount() {
        WebElement boutonMyAccount = driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/a/span[1]"));
        boutonMyAccount.click();
    }

    @And("je Clique Sur le Bouton Login")
    public void jeCliqueSurLeBoutonLogin() {
        WebElement boutonLogin = driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a"));
        boutonLogin.click();
    }

    @And("Je Saisie Email")
    public void jeSaisieEmail() {
        WebElement Email= driver.findElement(By.id("input-email"));
        Email.sendKeys("hajer.mekrazi@gmail.com");
    }

    @And("je Saisie Password")
    public void jeSaisiePassword() {
        WebElement Password = driver.findElement(By.id("input-password"));
        Password.sendKeys("hajer123");
    }

    @And("je Clique sur le Bouton Loginn")
    public void jeCliqueSurLeBoutonLoginn() {
        WebElement boutonLoginn = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input"));
        boutonLoginn.click();
    }

    @Then("Je me Redirige vers la Page Home")
    public void jeMeRedirigeVersLaPageHome() {
        String resultatattendu = driver.getCurrentUrl();
        String resultatobtenu = "https://awesomeqa.com/ui/index.php?route=account/account";
        if (resultatobtenu.equals(resultatattendu)) {
            System.out.println("testpassed");
        } else {
            System.out.println("testfailed");
        }
    }

    @When("je Clique sur le Bouton HoME")
    public void jeCliqueSurLeBoutonHOME() {
        WebElement boutonHome = driver.findElement(By.xpath("//*[@id=\"account-account\"]/ul/li[1]"));
        boutonHome.click();
    }

    @And("je clique sur Components")
    public void jeCliqueSurComponents() {
        WebElement Components= driver.findElement(By.xpath("//*[@id=\"menu\"]/div[2]/ul/li[3]/a"));
        Components.click();
    }

    @And("je clique sur Monitors")
    public void jeCliqueSurMonitors() {
        WebElement Monitors= driver.findElement(By.xpath("//*[@id=\"menu\"]/div[2]/ul/li[3]/div/div/ul/li[2]/a"));
        Monitors.click();
    }

    @And("Je clique sur le bouton AddToCart")
    public void jeCliqueSurLeBoutonAddToCart() {
        WebElement AddToCart= driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[2]/div/div[2]/div[2]/button[1]/span"));
        AddToCart.click();
    }

    @And("Je clique sur le bouton Shopping Cart")
    public void jeCliqueSurLeBoutonShoppingCart() {
        WebElement boutonShoppingCart= driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[4]/a/span"));
        boutonShoppingCart.click();
    }

    @And("Je saisie la quantite")
    public void jeSaisieLaQuantite() {
        WebElement Quantite= driver.findElement(By.xpath("//*[@id=\"content\"]/form/div/table/tbody/tr[1]/td[4]/div/input"));
        Quantite.sendKeys("2");
    }

    @And("Je clique sur le bouton Update")
    public void jeCliqueSurLeBoutonUpdate() {
        WebElement boutonUpdate= driver.findElement(By.xpath("//*[@id=\"content\"]/form/div/table/tbody/tr/td[4]/div/span/button[1]/i"));
        boutonUpdate.click();
    }

    @And("Je saisie sur le bouton Checkout")
    public void jeSaisieSurLeBoutonCheckout() {
        WebElement boutonCheckout= driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[2]/a"));
        boutonCheckout.click();
    }

    @Then("je me redirige vers la page Checkout")
    public void jeMeRedirigeVersLaPageCheckout() {
        String resultatattendu = driver.getCurrentUrl();
        String resultatobtenu = "https://awesomeqa.com/ui/index.php?route=checkout/checkout";
        if (resultatobtenu.equals(resultatattendu)) {
            System.out.println("testpassed");
        } else {
            System.out.println("testfailed");
        }
    }

    @When("Je clique sur new adress")
    public void jeCliqueSurNewAdress() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement NewAdress = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='collapse-payment-address']/div/form/div[3]/label"))
        );
        NewAdress.click();
    }

    @And("je saisie First Name")
    public void jeSaisieFirstName() {
        WebElement FirstName= driver.findElement(By.id("input-payment-firstname"));
        FirstName.sendKeys("hajer");
    }

    @And("je saisie Last Name")
    public void jeSaisieLastName() {
        WebElement LastName= driver.findElement(By.id("input-payment-lastname"));
        LastName.sendKeys("mekrazi");
    }

    @And("je saisie Company")
    public void jeSaisieCompany() {
        WebElement Company= driver.findElement(By.id("input-payment-company"));
        Company.sendKeys("no thing");
    }

    @And("je saisie Adresse A")
    public void jeSaisieAdresseA() {
        WebElement AdressA= driver.findElement(By.id("input-payment-address-1"));
        AdressA.sendKeys("mednin");
    }

    @And("je saisie Adresse B")
    public void jeSaisieAdresseB() {
        WebElement AdressB= driver.findElement(By.id("input-payment-address-2"));
        AdressB.sendKeys("mednin");
    }

    @And("je saisie City")
    public void jeSaisieCity() {
        WebElement City= driver.findElement(By.id("input-payment-city"));
        City.sendKeys("mednin");
    }

    @And("je saisie Post Code")
    public void jeSaisiePostCode() {
        WebElement PostCode= driver.findElement(By.id("input-payment-postcode"));
        PostCode.sendKeys("4110");
    }

    @And("je saisie Country")
    public void jeSaisieCountry() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement Country = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("input-payment-country")));
        Select select=new Select(Country);
        select.selectByVisibleText("Tunisia");
    }

    @And("je saisie Region")
    public void jeSaisieRegion() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("input-payment-zone"),
                "Medenine"
        ));
        WebElement region = driver.findElement(By.id("input-payment-zone"));
        new Select(region).selectByVisibleText("Medenine");
    }

    @And("je clique Sur le bouton continueA")
    public void jeCliqueSurLeBoutonContinueA() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement boutonContinueA = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"button-payment-address\"]")));
        boutonContinueA.click();
    }

    @And("je clique Sur le bouton continueB")
    public void jeCliqueSurLeBoutonContinueB() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement boutonContinueB = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"button-shipping-address\"]")));
        boutonContinueB.click();
    }

    @And("je clique Sur le bouton continueC")
    public void jeCliqueSurLeBoutonContinueC() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement boutonContinueC = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"button-shipping-method\"]")));
        boutonContinueC.click();
    }

    @And("je Croche Termsandconditions")
    public void jeCrocheTermsandconditions() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement Termsandconditions = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"collapse-payment-method\"]/div/div[2]/div/input[1]")));
        Termsandconditions.click();
    }

    @And("je clique Sur le bouton continueD")
    public void jeCliqueSurLeBoutonContinueD() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement boutonContinueD = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"button-payment-method\"]")));
        boutonContinueD.click();
    }

    @And("je clique Sur le bouton confirm order")
    public void jeCliqueSurLeBoutonConfirmOrder() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement boutonConfirmOrder= wait.until(
                ExpectedConditions.elementToBeClickable(By.id("button-confirm")));
        boutonConfirmOrder.click();
    }

    @Then("Order pocessed")
    public void Orderpocessed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Wait until success page URL appears
        wait.until(ExpectedConditions.urlContains("route=checkout/success"));

        WebElement successMessage = driver.findElement(By.xpath("//h1"));

        // Check if the message is correct
        if (successMessage.getText().equals("Your order has been placed!")) {
            System.out.println("Test Passed: Order was successfully processed.");
        } else {
            System.out.println("Test Failed: Order was not processed correctly.");
        }
    }
    }
