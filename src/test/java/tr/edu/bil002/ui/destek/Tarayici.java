package tr.edu.bil002.ui.destek;

import java.util.Map;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Her senaryo için ayrı bir tarayıcı açar ve senaryo sonunda kapatır.
 * PicoContainer aynı senaryodaki tüm adım sınıflarına aynı nesneyi verir.
 */
public class Tarayici {

    private WebDriver driver;

    public WebDriver driver() {
        if (driver == null) {
            driver = new ChromeDriver(secenekler());
        }
        return driver;
    }

    private static ChromeOptions secenekler() {
        ChromeOptions secenekler = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            secenekler.addArguments("--headless=new");
        }
        secenekler.addArguments("--window-size=1280,900", "--no-sandbox");
        // Chrome'un "parolanız sızdırılmış" penceresi ödeme akışının önünü kapatmasın.
        secenekler.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_leak_detection", false));
        // Chrome standart konumda değilse CHROME_BIN ile gösterilebilir.
        String chrome = System.getenv("CHROME_BIN");
        if (chrome != null && !chrome.isBlank()) {
            secenekler.setBinary(chrome);
        }
        return secenekler;
    }

    @After
    public void kapat(Scenario senaryo) {
        if (driver == null) {
            return;
        }
        try {
            if (senaryo.isFailed()) {
                byte[] goruntu = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                senaryo.attach(goruntu, "image/png", senaryo.getName());
            }
        } finally {
            driver.quit();
        }
    }
}
