package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilites.LoginCredentials;

import java.io.IOException;

public class TC_11_ValidatingPaymentPage extends BaseClass {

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

        Payment paymentpage = new Payment(getDriver());

        double actualPrice = paymentpage.getTotalPrice();
        double calculatedPrice = paymentpage.validatingPrice();

        Assert.assertEquals(actualPrice, calculatedPrice, 0.01, "Incorrect calculation");
    }
}
