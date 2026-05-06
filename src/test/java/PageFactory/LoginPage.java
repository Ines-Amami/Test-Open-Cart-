package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;
    @FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")
    WebElement logine;
    @FindBy(id ="input-email" )
    WebElement email;
    @FindBy(id ="input-password")
    WebElement password;
    @FindBy(xpath = "//*[@id=\"content\"]/div/div[2]/div/form/input")
    WebElement BtnLogin;


     public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }



    public void click_login(){logine.click();}
    public void setEmail(String EMAIL) {email.sendKeys(EMAIL);}
    public void setpassword(String PASSWORD) {password.sendKeys(PASSWORD);}
    public void clickBtnLogin() {BtnLogin.click();}
}
