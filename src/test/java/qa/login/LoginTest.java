package qa.login;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import qa.login.pages.LoginPage;

public class LoginTest {

    private WebDriver driver;
    private LoginPage page;

    @BeforeEach
    void setUp(){
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless","true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--no-sandbox","--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        page = new LoginPage(driver);
    }

    @AfterEach
    void tearDown(){
        if(driver != null){
            driver.quit();
        }
    }

    @Test
    void validLogin(){
        page.open();
        page.login("standard_user","secret_sauce");
        Assertions.assertTrue(page.isLoggedIn(),"Should navigate to inventory after valid login");
    }

    @Test
    void invalidLogin(){
        page.open();
        page.login("locked_out_user","wrong");
        Assertions.assertFalse(page.isLoggedIn(),"Should not login with wrong credentials");
    }
}
