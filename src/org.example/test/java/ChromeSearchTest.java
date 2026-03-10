import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ChromeSearchTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setup() throws MalformedURLException {
        UiAutomator2Options caps = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setPlatformVersion("14.0")
                .setAutomationName("UiAutomator2")
                .setAppPackage("com.android.chrome")
                .setAppActivity("com.google.android.apps.chrome.Main")
                .setNoReset(true);

        // חיבור לשרת (ללא wd/hub)
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void searchForKavim() {
        // איתור אלמנט החיפוש
        By searchBox = By.xpath("//android.view.View[@text='×']/preceding-sibling::android.widget.EditText");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchBox));

        input.clear();
        input.sendKeys("kavim");

        // לחיצה על כפתור החיפוש
        driver.findElement(By.xpath("//android.widget.Button[@resource-id='qdClwb']")).click();

        // שימוש בפונקציית הגלילה מה-Main
        AppOperations.swipeDown(driver);

        // לחיצה על התוצאה
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//android.widget.Button[contains(@resource-id,'tsuid_')]"))).click();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}