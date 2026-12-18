package tr.edu.bil002.ui.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Tüm sayfaların ortak eylemleri. Her etkileşim açık beklemeden (WebDriverWait) geçer. */
abstract class BasePage {

    protected static final String ADRES = "https://www.saucedemo.com/";

    protected final WebDriver driver;
    private final WebDriverWait bekle;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.bekle = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected static By veri(String ad) {
        return By.cssSelector("[data-test='" + ad + "']");
    }

    protected WebElement gorunur(By konum) {
        return bekle.until(ExpectedConditions.visibilityOfElementLocated(konum));
    }

    protected void tikla(By konum) {
        bekle.until(ExpectedConditions.elementToBeClickable(konum)).click();
    }

    protected void yaz(By konum, String metin) {
        WebElement alan = gorunur(konum);
        alan.clear();
        alan.sendKeys(metin);
    }

    protected String metin(By konum) {
        return gorunur(konum).getText();
    }

    protected List<String> metinler(By konum) {
        return driver.findElements(konum).stream().map(WebElement::getText).toList();
    }

    protected void adresiBekle(String parca) {
        bekle.until(ExpectedConditions.urlContains(parca));
    }

    protected void kaybolmasiniBekle(By konum) {
        bekle.until(ExpectedConditions.invisibilityOfElementLocated(konum));
    }
}
