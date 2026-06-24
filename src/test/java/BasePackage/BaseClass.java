package BasePackage;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.HasCdp;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BaseClass {

    public static ThreadLocal<WebDriver> driver;

    @BeforeClass
    @Parameters("browser")
    public void browserSetup1(String browser) throws IOException {

        Properties prop = new Properties();

        FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/configuration.properties");

        prop.load(file);

        String url = prop.getProperty("baseURL");

        // Chrome options

        ChromeOptions  option = new ChromeOptions();

        option.addArguments("--disable-notifications");

        option.addArguments("--diable-popup-blocking");

        // Creatiing the webdriver
        driver = new ThreadLocal<>();

        switch (browser)
        {
            case "chrome" : driver.set(new ChromeDriver(option)); break;

            case "edge" : driver.set(new EdgeDriver()); break;

            default: System.out.println("invalid browser");
        }

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        getDriver().get(url);

    }


    public static WebDriver getDriver()
    {
        return driver.get();
    }


    @AfterClass
    public void tearDown()
    {
        getDriver().quit();
    }

}
