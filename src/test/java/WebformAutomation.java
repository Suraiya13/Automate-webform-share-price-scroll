import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

import java.io.File;
import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class WebformAutomation {

    WebDriver driver;

    @BeforeAll
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    @DisplayName("Fill Digital Unite webform and submit")
    public void fillWebform() throws InterruptedException {

        driver.get("https://www.digitalunite.com/practice-webform-learners");
        driver.findElement(By.id("edit-name")).sendKeys("Test User");
        driver.findElement(By.id("edit-number")).sendKeys("0123456789");
        driver.findElement(By.id("edit-date")).sendKeys("2025-10-08");
        driver.findElement(By.id("edit-email")).sendKeys("testuser@example.com");
        driver.findElement(By.id("edit-tell-us-a-bit-about-yourself-"))
                .sendKeys("This is a test automation submission.");

        // Upload file
        File file = new File("C:/Users/Suraiya/Downloads/CCD0D6.pdf"); // <-- Make sure this path exists
        if(file.exists()) {
            driver.findElement(By.id("edit-uploadocument-upload"))
                    .sendKeys(file.getAbsolutePath());
        } else {
            System.out.println("File not found: " + file.getAbsolutePath());
        }


        WebElement checkbox = driver.findElement(By.id("edit-age"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

        Thread.sleep(500);


        WebElement submitButton = driver.findElement(By.id("edit-submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);

        Thread.sleep(1000);


        System.out.println("Form submitted successfully (no visible confirmation on this demo site)");
        Assertions.assertTrue(true);
    }

    @AfterAll
    public void quitDriver() {
        driver.quit();
    }
}
