package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilites.LoginCredentials;

import java.io.IOException;

public class TC_12_validatingCheckoutPage extends BaseClass {

    @Test
    public void validatingPayments() throws IOException {
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(LoginCredentials.loginUsername());

        loginPage.enterPassword(LoginCredentials.loginPassword());

        loginPage.clickLoginButton();

        Dashboard dashboard = new Dashboard(getDriver());

        dashboard.addBikeLightTocart();

        dashboard.clickAddtoCart();

        YourCart cart = new YourCart(getDriver());

        cart.clickCheckoutBtn();

        CheckoutPage checkout = new CheckoutPage(getDriver());

        checkout.enterCheckoutFirstname("Hanuma");

        checkout.enterCheckoutLastname("Vihari");

        checkout.enterZipcode("89888");

        checkout.clickContinueOnCheckout();

        Assert.assertTrue(checkout.clickFinishBtn(), "payment failed");
    }
}
