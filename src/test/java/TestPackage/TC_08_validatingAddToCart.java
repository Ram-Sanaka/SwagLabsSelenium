package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilites.LoginCredentials;

import java.io.IOException;

public class TC_08_validatingAddToCart extends BaseClass {

    @Test
    public void validateAddToCart() throws IOException {
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(LoginCredentials.loginUsername());

        loginPage.enterPassword(LoginCredentials.loginPassword());

        loginPage.clickLoginButton();

        Dashboard dashboard = new Dashboard(getDriver());

        boolean status = dashboard.validateAddToCart();

        Assert.assertTrue(status, "Incorrect Product");
    }
}
