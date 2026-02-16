package DriverConfig;


import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class DriverConfig {


    public  static ChromeOptions options;
    public static  WebDriver driver;


    @BeforeAll
    public static void setupClass() {

        WebDriver driver = new ChromeDriver();
        options = new ChromeOptions();
        options.addArguments("--start-maximized", "--incognito");
    }

    @Before
    public void setupTest() {
        driver = new ChromeDriver(options);
        driver.get("https://vsis.e-health.gov.az/login");


    }


    @After
    public void teardownTest(Scenario scenario) {


        if(driver != null ){
        driver.quit();}
        }





    @AfterAll
    public static void teardownClass() {
        System.out.println("All tests finished");
    }


    public static WebDriver getDriver() {
        return driver;
    }
}
