package qa.login.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private final WebDriver driver;
    private final By user = By.id("user-name");
    private final By pass = By.id("password");
    private final By btn  = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void open(){
        driver.get("https://www.saucedemo.com/");
    }

    public void login(String username, String password){
        driver.findElement(user).clear();
        driver.findElement(user).sendKeys(username);
        driver.findElement(pass).clear();
        driver.findElement(pass).sendKeys(password);
        driver.findElement(btn).click();
    }

    public boolean isLoggedIn(){
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public String getError(){
        WebElement e = driver.findElement(error);
        return e != null ? e.getText() : "";
    }
}
