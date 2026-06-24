package PageObjectPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class YourCart extends BasePage{

    WebDriver driver;

    public YourCart(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
    }

    @FindBy(css="#remove-sauce-labs-bike-light")
    WebElement bikelightRemoveBtn;

    @FindBy(css="#remove-sauce-labs-backpack")
    WebElement backpackRemoveBtn;

    @FindBy(css=".shopping_cart_badge")
    WebElement cartBadge;

    @FindBy(css="#continue-shopping")
    WebElement continueShoppingBtn;

    @FindBy(css="#checkout")
    WebElement checkoutBtn;
    // // validate remove item from the cart


    public boolean removeItem(String itemName)
    {

        int beforeCountInCart = Integer.parseInt(cartBadge.getText().trim());

        List<WebElement> itemsInCart =

                driver.findElements(By.cssSelector(".inventory_item_name"));

        for(WebElement item : itemsInCart)
        {
            if (item.getText().trim().equals(itemName)) {

                backpackRemoveBtn.click();

                int currentCountInCart = Integer.parseInt(cartBadge.getText().trim());

                if(currentCountInCart < beforeCountInCart)

                {
                    return true;
                }

            }

        }

        return false;

    }

    public void clickContinueShopping(){

        continueShoppingBtn.click();
    }

    public void clickCheckoutBtn()
    {
        checkoutBtn.click();
    }
}
