package stepdefinitions2;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import hooks.Hooks;
import io.cucumber.java.en.*;
public class  bookhotel {
	 WebDriver driver = Hooks.driver;
    @Given("User is on the Hotels page")
    public void user_is_on_the_hotels_page() {
        driver.get("https://phptravels.net/hotels");   
    }
    @When("User enters hotel location as {string}")
    public void user_enters_hotel_location_as(String location)throws InterruptedException {
    	JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("window.scrollBy(0, 200);");   
        WebElement locationInput = driver.findElement(By.id("select2-hotels_city-container"));
        locationInput.click();
        Thread.sleep(2000);
        WebElement searchBox = driver.findElement(By.xpath("//input[@role='searchbox']"));
        searchBox.sendKeys(location);
        Thread.sleep(2000);
        searchBox.sendKeys(Keys.ENTER);
    }
    @When("User selects check in date {string}")
    public void user_selects_check_in_date(String date)throws InterruptedException {
        WebElement checkIn = driver.findElement(By.id("checkin"));
        checkIn.click();
        Thread.sleep(4000);
        checkIn.clear();
        checkIn.sendKeys(date);
        Thread.sleep(2000);
    }
    @When("User selects check out date {string}")
    public void user_selects_check_out_date(String date)throws InterruptedException {
        WebElement checkOut = driver.findElement(By.id("checkout"));
        checkOut.click();
        Thread.sleep(4000);
        checkOut.clear();
        checkOut.sendKeys(date);
        Thread.sleep(5000);
    }
    @When("User selects number of adults {string}")
    public void userSelectsNumberOfAdults(String adults) throws InterruptedException {

        // Open travellers dropdown
        driver.findElement( By.xpath("//a[contains(@class,'travellers')]")).click();
        Thread.sleep(1000);
        int count = Integer.parseInt(adults);
        // Default adults = 2 → adjust if higher
        for (int i = 2; i < count; i++) {
            driver.findElement(By.xpath("(//i[contains(@class,'la-plus')])[1]")).click();
            Thread.sleep(5000);
        }
    }
    @When("User selects number of rooms {string}")
    public void userSelectsNumberOfRooms(String rooms) throws InterruptedException {
        int count = Integer.parseInt(rooms);
        // Default rooms = 1 → adjust if higher
        for (int i = 1; i < count; i++) {
            driver.findElement(By.xpath("(//i[contains(@class,'la-plus')])[2]")).click();
            Thread.sleep(5000);
        }
    }
    @When("User clicks on Search Hotels button")
    public void user_clicks_on_search_hotels_button()throws InterruptedException {
        driver.findElement(By.xpath(" //button[@type='submit']")).click();
        Thread.sleep(5000);
    }
    @When("User selects the first hotel from the list")
    public void user_selects_the_first_hotel_from_the_list() throws InterruptedException {
        Thread.sleep(8000); 
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 250);"); 
        driver.findElement(By.xpath("(//a[contains(text(),'Details')])[1]")).click();
    }
    @When("User clicks Book Now button")
    public void user_clicks_book_now_button() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[contains(text(),'Book Now')]")).click();
    }
    @When("User enters booking details")
    public void user_enters_booking_details()throws InterruptedException {
        driver.findElement(By.name("firstname")).sendKeys("Aafrin");
        Thread.sleep(2000);
        driver.findElement(By.name("lastname")).sendKeys("Iqbal");
        Thread.sleep(2000);
        driver.findElement(By.name("email")).sendKeys("aafrin123@gmail.com");
        Thread.sleep(2000);
        driver.findElement(By.name("confirmemail")).sendKeys("aafrin123@gmail.com");
        Thread.sleep(2000);
        driver.findElement(By.name("phone")).sendKeys("9876543210");
        Thread.sleep(2000);
        driver.findElement(By.name("address")).sendKeys("India");
        Thread.sleep(2000);
    }
    @When("User confirms the booking")
    public void user_confirms_the_booking()throws InterruptedException {
        driver.findElement(By.id("booking")).click();
        Thread.sleep(2000);
    }
    @Then("Booking should be successful")
    public void booking_should_be_successful() {
        boolean status = driver.findElement(By.xpath("//h2[contains(text(),'Booking')]")).isDisplayed();
        if (status) {
            System.out.println("Booking confirmed successfully!");
        }

        driver.quit();
    }
}