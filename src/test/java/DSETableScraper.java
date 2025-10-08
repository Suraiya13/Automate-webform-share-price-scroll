import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DSETableScraper {

    WebDriver driver;
    WebDriverWait wait;
    String url = "https://dsebd.org/latest_share_price_scroll_by_value.php";

    @BeforeAll
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    @DisplayName("Scrape DSE table and save to text file")
    public void scrapeTableAndSave() throws IOException {
        driver.get(url);

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table[contains(@class,'table')]")));

        BufferedWriter writer = new BufferedWriter(new FileWriter("DSE_table_data.txt"));
        List<WebElement> rows = driver.findElements(By.xpath("//table[contains(@class,'table')]/tbody/tr"));

        for (int i = 0; i < rows.size(); i++) {
            // Always re-find the row to avoid stale element
            WebElement row = driver.findElements(By.xpath("//table[contains(@class,'table')]/tbody/tr")).get(i);

            List<WebElement> cells = row.findElements(By.tagName("td"));
            List<WebElement> headers = row.findElements(By.tagName("th"));
            StringBuilder rowData = new StringBuilder();

            if (!headers.isEmpty()) {
                for (WebElement header : headers) {
                    rowData.append(header.getText().trim()).append("\t");
                }
            } else {
                for (WebElement cell : cells) {
                    rowData.append(cell.getText().trim()).append("\t");
                }
            }

            System.out.println(rowData);
            writer.write(rowData.toString());
            writer.newLine();
        }

        writer.close();
    }

    @AfterAll
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
