package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilites.LoginCredentials;

import java.io.IOException;

@Test
public class TC_07_validatingInitialCartCount extends BaseClass {

    public void validateIntialCartCount() throws IOException {
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(LoginCredentials.loginUsername());

        loginPage.enterPassword(LoginCredentials.loginPassword());

        loginPage.clickLoginButton();

        Dashboard dashboard = new Dashboard(getDriver());

        int count = dashboard.validateIntialCartBucketCount();

        Assert.assertEquals(0, count, "Initial cart count mis match");
    }
}
