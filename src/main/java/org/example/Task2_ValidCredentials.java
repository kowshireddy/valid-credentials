import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Task2_ValidCredentials {

    private static final String LOGIN_URL = "https://github.com/login";
    // Enter your real GitHub credentials to run locally, then revert to placeholders before pushing
    private static final String VALID_USER = "kowshireddy";
    private static final String VALID_PASS = "Kowshik@1084";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            driver.manage().window().maximize();
            driver.get(LOGIN_URL);

            // 1. Enter valid credentials on GitHub login page
            WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login_field")));
            WebElement passField = driver.findElement(By.id("password"));
            WebElement signInBtn = driver.findElement(By.name("commit"));

            userField.clear();
            userField.sendKeys(VALID_USER);
            passField.clear();
            passField.sendKeys(VALID_PASS);
            signInBtn.click();

            // 2. Verify GitHub home dashboard opens
            wait.until(ExpectedConditions.urlToBe("https://github.com/"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("header")));

            System.out.println("PASS [Task 2]: Valid credentials entered - Git opened successfully.");

        } catch (Exception e) {
            System.out.println("Handled exception in Task 2: " + e.getMessage());
        } finally {
            // 3. Always capture screenshot before closing browser
            try {
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File dest = new File("screenshots/task2_valid_credentials.png");
                FileUtils.copyFile(src, dest);
                System.out.println("Screenshot saved: " + dest.getAbsolutePath());
            } catch (IOException io) {
                System.out.println("Screenshot failed: " + io.getMessage());
            }
            driver.quit();
        }
    }
}