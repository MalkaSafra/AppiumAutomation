import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Collections;

public class AppOperations {

    // משימה 2: ENUM עבור התפריט הראשי של ההגדרות
    public enum SettingsMenu {
        SYSTEM("System"),
        ABOUT("About emulated device"),
        NETWORK("Network & internet"),
        BATTERY("Battery");

        private final String text;
        SettingsMenu(String text) { this.text = text; }
        public String getText() { return text; }
    }

    // פונקציית גלילה גנרית (Swipe Down)
    public static void swipeDown(AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int x = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.3);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), x, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
}