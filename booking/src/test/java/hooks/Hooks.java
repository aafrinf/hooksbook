package hooks;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.*;
public class Hooks {
    public static WebDriver driver;
    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            // Create folder if not exists
            String folderName = "FailedScreenshots";
            File screenshotDir = new File(folderName);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdir();
            }
            // Create unique file name
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = scenario.getName().replace(" ", "_") + "_" + timestamp + ".png";
            String filePath = folderName + File.separator + fileName;
            // Take screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            try {
                FileUtils.copyFile(src, new File(filePath));
                System.out.println("📸 Screenshot saved at: " + filePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        // Quit browser after every scenario
        if (driver != null) {
            driver.quit();
        }
    }
}