package stepdefinitions2;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.en.*;
import hooks.Hooks;
public class step2 {
    WebDriver driver = Hooks.driver;
    @Given("I am on the PHPTravels login page")
    public void i_am_on_the_phptravels_login_page() {
        driver.get("https://phptravels.net/login");
    }
    @When("I enter valid email and valid password")
    public void i_enter_valid_email_and_valid_password() throws InterruptedException {
    	Thread.sleep(1000);
    	 JavascriptExecutor js = (JavascriptExecutor) driver;
         js.executeScript("window.scrollBy(0, 100);");   
        driver.findElement(By.id("email")).sendKeys("user@phptravels.com");
        Thread.sleep(5000);
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("window.scrollBy(0, 200);");   
        driver.findElement(By.id("password")).sendKeys("demouser");
        Thread.sleep(5000);
    }
    @And("I click on the login button")
    public void i_click_on_the_login_button()throws InterruptedException {
        WebElement loginBtn = driver.findElement(By.id("submitBTN"));
        loginBtn.click();
        Thread.sleep(10000);
    }
    @Then("I should be redirected to the user dashboard")
    public void i_should_be_redirected_to_the_user_dashboard() {
        boolean status = driver.getCurrentUrl().contains("dashboard");
        if (!status) {
            throw new AssertionError("Dashboard not reached!");
        }
    }
    @Then("I should see the welcome message on the dashboard")
    public void i_should_see_the_welcome_message_on_the_dashboard() {
        boolean message = driver.getPageSource().contains("Hi") 
                       || driver.getPageSource().contains("Welcome");
        if (!message) {
            throw new AssertionError("Welcome message not found!");
        }
    }
    // INVALID LOGIN
    @When("I enter valid email and invalid password")
    public void i_enter_valid_email_and_invalid_password()throws InterruptedException {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 100);");    
        driver.findElement(By.id("email")).sendKeys("user@phptravels.com");
        Thread.sleep(5000);
        JavascriptExecutor js2 = (JavascriptExecutor) driver;
        js2.executeScript("window.scrollBy(0, 100);");    
        driver.findElement(By.id("password")).sendKeys("wrong123");
        Thread.sleep(5000);
    }
    @And("I click on the login button with invalid")
    public void i_click_on_the_login_button_with_invalid()throws InterruptedException {
        WebElement loginBtn = driver.findElement(By.id("submitBTN11"));
        loginBtn.click();
        Thread.sleep(15000);
    }
    @Then("I should see an error message indicating invalid credentials")
    public void i_should_see_an_error_message_indicating_invalid_credentials() {
        boolean error = driver.getPageSource().contains("Invalid");
        if (!error) {
            throw new AssertionError("Invalid login message not visible!");
        }
    }
}