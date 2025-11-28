package selenium_scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class full_script {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver",
                "/Users/sadmanchy/Desktop/SQA/Selenium Webdriver/chromeDriver/chromedriver");

        // ✅ Disable Chrome password manager & credential prompts
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            // 1. Open the demo website
            driver.get("https://katalon-demo-cura.herokuapp.com/");
            System.out.println("Opened Katalon Demo site");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 2. Go to login page
            wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-make-appointment"))).click();

            // 3. Enter credentials
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt-username"))).sendKeys("John Doe");
            driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
            driver.findElement(By.id("btn-login")).click();
            System.out.println("Clicked login button");

            // 4. Wait for the main page to appear
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("combo_facility")));
            System.out.println("✅ Login successful: Appointment form loaded.");

            // 5. Select facility
            Select facilityDropdown = new Select(driver.findElement(By.id("combo_facility")));
            facilityDropdown.selectByVisibleText("Hongkong CURA Healthcare Center");

            // 6. Check "Apply for hospital readmission"
            driver.findElement(By.id("chk_hospotal_readmission")).click();

            // 7. Select Medicaid program
            driver.findElement(By.id("radio_program_medicaid")).click();

            // 8. Pick a visit date
            driver.findElement(By.id("txt_visit_date")).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//td[@class='day' and text()='20']"))).click();

            // 9. Add a comment
            driver.findElement(By.id("txt_comment")).sendKeys("Automated appointment test");

            // 10. Click “Book Appointment”
            driver.findElement(By.id("btn-book-appointment")).click();

            // 11. Verify confirmation page
            WebElement confirmationHeader = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Appointment Confirmation']"))
            );

            if (confirmationHeader.isDisplayed()) {
                System.out.println("✅ Appointment booked successfully!");
            } else {
                System.out.println("❌ Appointment booking failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("Browser closed.");
        }
    }
}
