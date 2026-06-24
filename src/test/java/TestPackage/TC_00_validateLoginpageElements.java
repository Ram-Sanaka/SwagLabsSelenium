package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_00_validateLoginpageElements extends BaseClass {

    @Test
    public void validateLoginpageElements()
    {
        LoginPage loginpage = new LoginPage(getDriver());

        Assert.assertTrue(loginpage.isUsernameEnabled(), "Username is not enabled");

        Assert.assertTrue(loginpage.isPasswordEnabled(), "Password is not enabled");

        Assert.assertTrue(loginpage.isLoginbtnClikable(), "login Button is not enabled");
    }

}
