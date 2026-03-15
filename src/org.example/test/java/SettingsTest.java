import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class SettingsTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setup() throws MalformedURLException {
        UiAutomator2Options caps = new UiAutomator2Options()
                .setAppPackage("com.android.settings")
                .setAppActivity("com.android.settings.Settings")
                .setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void testSettingsNavigation() {
        // 3. גללי עד System ולחצי עליו (שימוש ב-Enum שיצרנו)
        boolean isFound = false;
        String systemText = AppOperations.SettingsMenu.SYSTEM.getText();

        while (!isFound) {
            try {
                driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + systemText + "\")")).click();
                isFound = true;
            } catch (Exception e) {
                AppOperations.swipeDown(driver);
            }
        }

        // ודאי שנכנסנו לתפריט SYSTEM
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(@text,'System')]")));

        // 4. לחצי על About (שימוש ב-Enum)
        String aboutText = AppOperations.SettingsMenu.ABOUT.getText();
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"About\")")).click();

        // 5. ודאי שעלה דף About
        Assertions.assertTrue(driver.getPageSource().contains("device") || driver.getPageSource().contains("About"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}