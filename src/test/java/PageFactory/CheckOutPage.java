package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckOutPage {
    WebDriver driver;
    @FindBy (xpath="//*[@id=\"top-links\"]/ul/li[5]")
    WebElement BtnCheckOut;
    @FindBy(xpath="//*[@id=\"input-payment-firstname\"]")
    WebElement Firstname;
    @FindBy(id="input-payment-lastname")
    WebElement LastNAME;
    @FindBy(id="input-payment-address-1")
    WebElement Address;
    @FindBy(id="input-payment-city")
    WebElement City;
    @FindBy(id="input-payment-postcode")
    WebElement Postcode;
    @FindBy(id="input-payment-country")
    WebElement Country;
    @FindBy(xpath="//*[@id=\"input-payment-zone\"]")
    WebElement Region;
    @FindBy(id="button-payment-address")
    WebElement BtnPayment;
    @FindBy(id="button-shipping-address")
    WebElement BtnShipping;
    @FindBy(id="button-shipping-method")
    WebElement BtnShippingMethod;
    @FindBy(xpath = "//*[@id=\"collapse-payment-method\"]/div/div[2]/div/input[1]")
    WebElement TermsConditions;
    @FindBy(id="button-payment-method")
    WebElement BtnPaymentMethod;
    @FindBy(id="button-confirm")
    WebElement BtnConfirm;
    @FindBy(xpath = "//*[@id=\"content\"]/div/div/a")
    WebElement PaymentSuccess;

      public CheckOutPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void clickBtnCheckOut() {BtnCheckOut.click();}
    public void setFirstname(String FIRSTNAME) {Firstname.sendKeys(FIRSTNAME);}
    public void setLastname(String LASTNAME) {LastNAME.sendKeys(LASTNAME);}
    public void setaddress(String ADDRESS) {Address.sendKeys(ADDRESS);}
    public void setCity(String CITY) {City.sendKeys(CITY);}
    public void setPostcode(String POSTCODE) {Postcode.sendKeys(POSTCODE);}
    public void setCountry(String COUNTRY) {
        Select select=new Select(Country);
        select.selectByVisibleText(COUNTRY);}
    public void setRegion(String REGION) {
          Select select=new Select(Region);
          select.selectByVisibleText(REGION);}
    public void clickBtnPayment() {BtnPayment.click();}
    public void clickBtnShipping() {BtnShipping.click();}
    public void clickBtnShippingMethod() {BtnShippingMethod.click();}
    public void clickBtnTermsConditions(){TermsConditions.click();}
    public void clickBtnPaymentMethod(){BtnPaymentMethod.click();}
    public void clickBtnConfirm(){BtnConfirm.click();}
    public void clickPaymentSuccess(){PaymentSuccess.click();}
}