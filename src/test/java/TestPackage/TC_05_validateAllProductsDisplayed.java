package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilites.LoginCredentials;

import java.io.IOException;

@Test
public class TC_05_validateAllProductsDisplayed extends BaseClass {

    public void validatingAllProducts() throws IOException {
        LoginPage loginpage = new LoginPage(getDriver());

        loginpage.enterUsername(LoginCredentials.loginUsername());

        loginpage.enterPassword(LoginCredentials.loginPassword());

        loginpage.clickLoginButton();

        Dashboard dashboard = new Dashboard(getDriver());

        int count_of_products = dashboard.validateAllProducts();

        Assert.assertEquals(6, count_of_products, "Products are not completely dispalyed");
    }
}
