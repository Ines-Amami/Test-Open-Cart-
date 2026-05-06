package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
    WebDriver driver;
    @FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]")
    WebElement loginorregister;
    @FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]")
    WebElement register;
    @FindBy(id="input-firstname")
    WebElement firstname;
    @FindBy(id="input-lastname")
    WebElement lastname;
    @FindBy(id="input-email")
    WebElement email;
    @FindBy(id="input-telephone")
    WebElement telephone;
    @FindBy(id="input-password")
    WebElement password;
    @FindBy(id="input-confirm")
    WebElement confirm;
    @FindBy(xpath = "//*[@id=\"content\"]/form/fieldset[3]/div/div/label[1]/input")
    WebElement Subscribe;
    @FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[1]")
    WebElement Policy;
    @FindBy(xpath = "//*[@id=\"content\"]/form/div/div/input[2]")
    WebElement BtnContinu;
    @FindBy(xpath = "//*[@id=\"content\"]/div/div/a")
    WebElement btnFinal;
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
     public void clickloginorregister(){loginorregister.click();}
    public void clickregister(){register.click();}
    public void setFirstname(String FIRSTNAME) {firstname.sendKeys(FIRSTNAME);}
    public void setLastname(String LASTNAME ){lastname.sendKeys(LASTNAME);}
    public void setEmail(String EMAIL) {email.sendKeys(EMAIL);}
    public void setTelephone(String TELEPHONE) {telephone.sendKeys(TELEPHONE);}
    public void setpasword(String PASSWORD) {password.sendKeys(PASSWORD);}
    public void setConfirm(String CONFIRM) {confirm.sendKeys(CONFIRM);}
    public void clicksubscribe(){Subscribe.click();}
    public void clickPolicy(){Policy.click();}
    public void clickBtnContinu(){BtnContinu.click();}
    public void clickbtnFinal(){btnFinal.click();}




}
