package PageObjectPackage;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.List;


public class Dashboard extends BasePage {

    WebDriver driver;

    public Dashboard(WebDriver driver)
    {
        super(driver);

        this.driver = driver;
    }

    @FindBy(css=".app_logo")
    WebElement logoTitle;

    @FindBy(xpath = "//span[normalize-space() ='Products']")
    WebElement homePageProductTitle;

    @FindBy(css="#logout_sidebar_link")
    WebElement logoutbtn;

    @FindBy(css="#react-burger-menu-btn")
    WebElement menubtn;

    @FindBy(css="#shopping_cart_container")
    WebElement shoppingCartContainer;

    @FindBy(xpath = "//a[@id='item_4_title_link']//div")
    WebElement backpack;

    @FindBy(css="#add-to-cart-sauce-labs-backpack")
    WebElement addtocartBackpack;

    @FindBy(css="#add-to-cart-sauce-labs-bike-light")
    WebElement addtocartBikeLight;


    // checking if the app logo is visible and the text

    public boolean validateLogoVisiblity()
    {

        if(logoTitle.isDisplayed())
        {
            return true;
        }

        return false;
    }


    public boolean validateLogoTitle()
    {

        String logotitle = logoTitle.getText().trim();

        if(logotitle.equals("Swag Labs"))
        {
            return true;
        }

        return false;
    }
    // validate login success


    public boolean validateLoginSuccess()
    {
        boolean status = false;

        try {
            String homePageTitle = homePageProductTitle.getText();


            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.visibilityOf(homePageProductTitle));


            if (homePageTitle.equals("Products")) {
                status = true;

                wait.until(ExpectedConditions.visibilityOf(menubtn));

                menubtn.click();

                wait.until(ExpectedConditions.visibilityOf(logoutbtn));

                logoutbtn.click();
            }

          }

            catch(Exception e)
            {
                status = false;

            }

           return status;

    }


    public String gettingTheURL()
    {
        return driver.getCurrentUrl();
    }

    //validating products name

    public int validateProductNames()
    {

       int countOfEmptyProductNames= 0;

        List<WebElement> productNames =

                driver.findElements(By.cssSelector(".inventory_item_name "));

        for(WebElement productname : productNames)
        {
            if(productname.getText().trim().isEmpty())
            {
                countOfEmptyProductNames++;
            }
        }

        return countOfEmptyProductNames;
    }


    public int validateProductPrice()
    {

        int countOfEmptyProductPrice= 0;

        List<WebElement> productPrices =

                driver.findElements(By.cssSelector(".inventory_item_price "));

        for(WebElement productprice : productPrices)
        {
            if(productprice.getText().trim().isEmpty())
            {
                countOfEmptyProductPrice++;
            }
        }

        return countOfEmptyProductPrice;
    }


    public int validateAllProducts()
    {
        List<WebElement> listofproducts =

                driver.findElements(By.xpath("//div[@class = 'inventory_list']//div[@class= 'inventory_item']"));

                 int count_of_products = listofproducts.size();

                 return count_of_products;
    }


    public int validateIntialCartBucketCount()
    {

        List<WebElement> cartBucket=

                driver.findElements(By.cssSelector("#shopping_cart_badge"));


        if(cartBucket.isEmpty())
        {
            return 0;
        }

        return Integer.parseInt(cartBucket.get(0).getText());
    }

    // validate add to cart

    public boolean validateAddToCart()
    {
        boolean status = false;

        String expectedProduct = backpack.getText().trim();

        System.out.println(expectedProduct);

        addtocartBackpack.click();

        shoppingCartContainer.click();

        List<WebElement> actualProducts =
        driver.findElements(By.cssSelector(".inventory_item_name"));

        for(WebElement actualProduct : actualProducts)
        {
            String productInCart = actualProduct.getText().trim();

            if(expectedProduct.equals(productInCart))
            {
                status = true;
                break;
            }

            System.out.println(productInCart);
        }


        return status;
    }


    public void clickAddtoCart()
    {
        shoppingCartContainer.click();
    }


    public void addBackPackToCart()
    {
        addtocartBackpack.click();
    }

    public void addBikeLightTocart()
    {
        addtocartBikeLight.click();
    }
}


