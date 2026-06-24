package TestPackage;

import BasePackage.BaseClass;
import PageObjectPackage.Dashboard;
import PageObjectPackage.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilites.ExcelUtility;

import java.io.FileInputStream;
import java.io.IOException;

public class TC_01_Login_DataProvider extends BaseClass {

    @DataProvider(name = "logindata" )
    public String[][]  loginData() throws IOException {

        String file = System.getProperty("user.dir")+"\\testData\\SauceDemoLoginData.xlsx";

        FileInputStream fs = new FileInputStream(file);

        ExcelUtility excel = new ExcelUtility(file);

        int rows = excel.getRowCount("Sheet1");

        int cols = excel.getCellCount("Sheet1", 1);


        String data [][] = new String [rows][cols];

        for(int row = 1; row<=rows; row++)
        {
            for(int col = 0; col<cols; col++)
            {
               data[row-1][col] = excel.getCellData("Sheet1", row, col);
            }
        }

        return data;

    }

    @Test(dataProvider ="logindata", retryAnalyzer = utilites.MyRetryAnalyzer.class)
    public void verfiyingLogin(String username, String password)
    {
        LoginPage loginpage = new LoginPage(getDriver());

        loginpage.enterUsername(username);

        loginpage.enterPassword(password);

        loginpage.clickLoginButton();

        Dashboard homepage = new Dashboard(getDriver());

        Assert.assertTrue(homepage.validateLoginSuccess(), "Login Failed");
    }
}
