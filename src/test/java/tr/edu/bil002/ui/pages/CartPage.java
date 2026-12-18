package tr.edu.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Sepet sayfası: ürün listesi, ürün çıkarma ve ödemeye geçiş. */
public class CartPage extends BasePage {

    private static final By URUN_ADI = veri("inventory-item-name");
    private static final By ODEME = veri("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> urunler() {
        gorunur(ODEME);
        return metinler(URUN_ADI);
    }

    public void cikar(String urun) {
        By dugme = veri("remove-" + urun.toLowerCase(java.util.Locale.ROOT).replace(' ', '-'));
        tikla(dugme);
        kaybolmasiniBekle(dugme);
    }

    public void odemeyeGec() {
        tikla(ODEME);
        adresiBekle("checkout-step-one.html");
    }
}
