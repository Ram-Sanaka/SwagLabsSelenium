package PageObjectPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    WebDriver driver;

    public LoginPage(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
    }

    @FindBy(css="#user-name")
    WebElement username;

    @FindBy(css="#password")
    WebElement password;

    @FindBy(css = "#login-button")
    WebElement loginbtn;



    // Action methods

    public boolean isUsernameEnabled()
    {
        return username.isEnabled();
    }

    public boolean isPasswordEnabled()
    {
        return password.isEnabled();
    }

    public boolean isLoginbtnClikable()
    {
        return loginbtn.isEnabled();
    }

    // sending data

    public void enterUsername(String userName)
    {
        username.click();
        username.clear();
        username.sendKeys(userName);
    }

    public void enterPassword(String pass)
    {
        password.click();
        password.clear();
        password.sendKeys(pass);
    }

    public void clickLoginButton()
    {
        loginbtn.click();
    }



}
