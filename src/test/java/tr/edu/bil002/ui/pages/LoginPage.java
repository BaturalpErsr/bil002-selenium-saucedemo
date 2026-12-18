package tr.edu.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Giriş sayfası: kullanıcı adı, parola ve hata kutusu. */
public class LoginPage extends BasePage {

    private static final By KULLANICI = veri("username");
    private static final By PAROLA = veri("password");
    private static final By GIRIS = veri("login-button");
    private static final By HATA = veri("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void ac() {
        driver.get(ADRES);
        gorunur(GIRIS);
    }

    public void girisYap(String kullanici, String parola) {
        yaz(KULLANICI, kullanici);
        yaz(PAROLA, parola);
        tikla(GIRIS);
    }

    public String hataMesaji() {
        return metin(HATA);
    }

    public boolean girisDugmesiGorunuyor() {
        return gorunur(GIRIS).isDisplayed();
    }
}
