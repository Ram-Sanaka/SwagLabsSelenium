package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utilites.LoginCredentials;

import java.io.IOException;

public class TC_04_validateTheDashboardTitleAndVisiblity extends BaseClass {

    @Test
    public void validateTitleAndVisiblity() throws IOException {
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(LoginCredentials.loginUsername());

        loginPage.enterPassword(LoginCredentials.loginPassword());

        loginPage.clickLoginButton();


        Dashboard dashboard = new Dashboard(getDriver());

        SoftAssert softassert = new SoftAssert();

        softassert.assertTrue(dashboard.validateLogoTitle(), "Logo Title Mismatch");

        softassert.assertTrue(dashboard.validateLogoVisiblity(), "Logo is not Displayed");

        softassert.assertAll();
    }
}
