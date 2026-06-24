package PageObjectPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage{

    WebDriver driver;

    public CheckoutPage(WebDriver driver)
    {
        super(driver);

        this.driver = driver;
    }

    @FindBy(xpath = "//span[@data-test='title']")
    WebElement checkoutpageHeading;

    @FindBy(css="#first-name")
    WebElement firstname;

    @FindBy(css="#last-name")
    WebElement lastname;

    @FindBy(css="#postal-code")
    WebElement zipcode;

    @FindBy(css="#continue")
    WebElement continueBtn;

    @FindBy(css="#finish")
    WebElement finishBtn;

    // WebPage Title validation

    public boolean validateCheckoutpageHeading()
    {
        String title = checkoutpageHeading.getText().trim();

        if(title.contains("Checkout: Your Information"))
        {
            return true;
        }

        return false;
    }


    public void enterCheckoutFirstname(String fname)
    {
        firstname.sendKeys(fname);
    }


    public void enterCheckoutLastname(String lname)
    {
        lastname.sendKeys(lname);
    }

    public void enterZipcode(String zcode)
    {
        zipcode.sendKeys(zcode);
    }

    public void clickContinueOnCheckout()
    {
        continueBtn.click();
    }

    public boolean clickFinishBtn() {

        finishBtn.click();

        String checkoutMessage = driver.findElement(By.cssSelector(".complete-header")).getText();

        if(checkoutMessage.trim().contains("Thank you for your order!"))
        {
            return true;
        }

        return false;

    }



}


