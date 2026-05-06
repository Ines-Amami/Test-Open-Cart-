package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage {
    WebDriver driver;

    @FindBy(xpath="//*[@id=\"menu\"]/div[2]/ul/li[7]/a")
    WebElement BtnCamera;
    @FindBy(xpath = "//*[@id=\"content\"]/div[2]/div[2]/div/div[2]/div[2]/button[1]")
    WebElement AddToCart;
    @FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[4]")
    WebElement Cart;
    @FindBy (xpath = "//*[@id=\"content\"]/form/div/table/tbody/tr/td[4]/div/input")
    WebElement Quantite;
    @FindBy(xpath ="//*[@id=\"content\"]/form/div/table/tbody/tr/td[4]/div/span/button[1]")
    WebElement Refresh;



    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void clickBtnCamera(){BtnCamera.click();}
    public void clickAddToCart(){AddToCart.click();}
    public void clickCart(){Cart.click();}
    public void setQuantite(String QUANTITE) {Quantite.sendKeys(QUANTITE);}
    public void clickRefresh(){Refresh.click();}
}
