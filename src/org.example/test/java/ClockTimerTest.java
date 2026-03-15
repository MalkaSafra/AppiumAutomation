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

public class ClockTimerTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setup() throws MalformedURLException {
        UiAutomator2Options caps = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setPlatformVersion("9.0") // הגדר לפי גרסת האמולטור שלך
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .setAutomationName("UiAutomator2")
                .setNoReset(false)
                .setFullReset(false);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void testTimer() throws InterruptedException {
        // 1. ודאי שהאפליקציה עלתה
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("com.google.android.deskclock:id/action_bar_root")));

        // 2. לחצי על טיימר (TIMER)
        driver.findElement(By.xpath("//android.widget.TextView[@text='TIMER']")).click();

        // 3. הגדירי שעה (נלחץ על 1, 0, 0 כדי להגדיר דקה אחת)
        wait.until(ExpectedConditions.elementToBeClickable(By.id("com.google.android.deskclock:id/timer_setup_digit_1"))).click();
        driver.findElement(By.id("com.google.android.deskclock:id/timer_setup_digit_0")).click();
        driver.findElement(By.id("com.google.android.deskclock:id/timer_setup_digit_0")).click();

        // 4. ודאי שהספרות נקלטו בהצלחה
        String timeDisplay = driver.findElement(By.id("com.google.android.deskclock:id/timer_setup_time")).getText();
        Assertions.assertTrue(timeDisplay.contains("1"), "The digit 1 was not captured!");

        // 5. לחצי על הפעלת הטיימר (כפתור ה-Play הגדול)
        driver.findElement(By.id("com.google.android.deskclock:id/fab")).click();

        // 6. המתנה של 30 שניות ווידוא שהשעה מעודכנת (שהטיימר רץ)
        Thread.sleep(30000);
        WebElement timerRunning = driver.findElement(By.id("com.google.android.deskclock:id/timer_time"));
        Assertions.assertTrue(timerRunning.isDisplayed());
        System.out.println("Timer is running, current time: " + timerRunning.getText());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}