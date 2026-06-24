package PageObjectPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class Payment extends BasePage{

    WebDriver driver ;

    public Payment(WebDriver driver)
    {
        super(driver);

        this.driver = driver;
    }

    @FindBy(xpath = "//span[@data-test='title']")
    WebElement paymentPageHeader;




    public boolean validatePaymentHeader()
    {
        String title = paymentPageHeader.getText().trim();

        if(title.contains("Checkout: Overview"))
        {
            return true;
        }

        return false;

    }

    public double validatingPrice()
    {
        double calculatedTotalPrice = 0;

        List<WebElement> prices =
        driver.findElements(By.cssSelector(".inventory_item_price"));

        for(WebElement price : prices)
        {
            double calprice = Double.parseDouble(price.getText().replace("$", "").trim());

            calculatedTotalPrice = calculatedTotalPrice + calprice;
        }


        WebElement tax = driver.findElement(By.cssSelector(".summary_tax_label"));

        double givenTax = Double.parseDouble(tax.getText().replace("Tax: $", "").trim());

        calculatedTotalPrice = calculatedTotalPrice + givenTax;

        System.out.println(calculatedTotalPrice);

        return calculatedTotalPrice;

    }

    public double getTotalPrice()
    {

        WebElement total_price = driver.findElement(By.cssSelector(".summary_total_label"));

        double actualPrice = Double.parseDouble(total_price.getText().replace("Total: $","").trim());

        return actualPrice;

    }


}
