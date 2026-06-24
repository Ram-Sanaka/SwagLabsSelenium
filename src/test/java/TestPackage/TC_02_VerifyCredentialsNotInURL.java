package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class TC_02_VerifyCredentialsNotInURL extends BaseClass {

    public void validLogin()
    {
        String username ="standard_user";

        String password = "secret_sauce";

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(username);

        loginPage.enterPassword(password);

        loginPage.clickLoginButton();

        Dashboard dashboard = new Dashboard(getDriver());

        String url = dashboard.gettingTheURL();

        Assert.assertFalse(url.contains(username), "username is visible in the URL");

        Assert.assertFalse(url.contains(password),"Password is visible in the URL");
    }
}
