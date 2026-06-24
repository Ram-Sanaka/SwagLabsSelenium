package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilites.LoginCredentials;

import java.io.IOException;

public class TC_06_ValidatingProductNamesAndPrices extends BaseClass {

    @Test
    public void validateAllProductNamesAndPrices() throws IOException {
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(LoginCredentials.loginUsername());

        loginPage.enterPassword(LoginCredentials.loginPassword());

        loginPage.clickLoginButton();


        Dashboard dashboard = new Dashboard(getDriver());

        int count_of_productnames = dashboard.validateProductNames();

        int count_of_productprices = dashboard.validateProductPrice();

        if(count_of_productnames > 0 || count_of_productprices > 0)
        {
            Assert.fail(

                    "Number Of Empty Product Names :" + count_of_productnames +

                    ", Number Of Empty Product Prices :" + count_of_productprices
            );
        }

    }
}
