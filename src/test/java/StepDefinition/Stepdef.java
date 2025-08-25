package StepDefinition;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import PageObject.LoginPage;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Stepdef {

    public WebDriver driver;
    public LoginPage loginPg;

    @Given("User Launch Chrome browser")
    public void user_launch_chrome_browser() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setCapability("unhandledPromptBehavior", "dismiss");  // auto-dismiss unexpected alerts
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        loginPg = new LoginPage(driver);
    }

    @When("User opens URL {string}")
    public void user_opens_url(String url) {
        driver.get(url);
    }

    @When("User enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String emailadd, String password) {
        loginPg.enterEmail(emailadd);
        loginPg.enterPassword(password);
    }

    @When("Click on Login")
    public void click_on_login() {
        loginPg.clickOnLoginButton();
    }

    @Then("Page Title should be {string}")
    public void page_title_should_be(String expectedTitle) {

        // handle any unexpected alert first
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Unexpected alert detected: " + alert.getText());
            alert.accept(); // accept and continue
        } catch (NoAlertPresentException e) {
            // no alert, continue
        }

        String actualTitle = driver.getTitle().trim();
        System.out.println("Expected Title: " + expectedTitle);
        System.out.println("Actual Title: " + actualTitle);

        Assert.assertEquals("Page title mismatch!", expectedTitle.trim(), actualTitle);
    }

    @When("User click on Log out link")
    public void user_click_on_log_out_link() {
        loginPg.clickOnLogOutButton();
    }

    @When("close browser")
    public void close_browser() {
        driver.quit();
    }
}