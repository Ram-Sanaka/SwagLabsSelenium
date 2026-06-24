package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import PageObjectPackage.YourCart;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilites.LoginCredentials;

import java.io.IOException;

public class TC_09_validatingRemoveItemFromCart extends BaseClass {


    @Test
    public void validateRemoveItem() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(LoginCredentials.loginUsername());

        loginPage.enterPassword(LoginCredentials.loginPassword());

        loginPage.clickLoginButton();

        Dashboard dashboard = new Dashboard(getDriver());

        YourCart cart = new YourCart(getDriver());

        dashboard.addBackPackToCart();

        dashboard.clickAddtoCart();

        cart.clickContinueShopping();

        dashboard.addBikeLightTocart();

        dashboard.clickAddtoCart();

        boolean status = cart.removeItem("Sauce Labs Backpack");

        Assert.assertTrue(status, "Unable to delete the item in cart");

    }
}
