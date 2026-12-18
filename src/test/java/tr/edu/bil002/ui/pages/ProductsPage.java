package tr.edu.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/** Ürün listesi: sıralama, sepete ekleme, sepet rozeti ve menüden çıkış. */
public class ProductsPage extends BasePage {

    private static final By BASLIK = veri("title");
    private static final By SIRALAMA = veri("product-sort-container");
    private static final By URUN_ADI = veri("inventory-item-name");
    private static final By URUN_FIYATI = veri("inventory-item-price");
    private static final By ROZET = veri("shopping-cart-badge");
    private static final By SEPET = veri("shopping-cart-link");
    private static final By MENU = By.id("react-burger-menu-btn");
    private static final By CIKIS = veri("logout-sidebar-link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void dogrudanAc() {
        driver.get(ADRES + "inventory.html");
    }

    public String baslik() {
        adresiBekle("inventory.html");
        return metin(BASLIK);
    }

    private static By urunDugmesi(String islem, String urun) {
        return veri(islem + "-" + urun.toLowerCase(java.util.Locale.ROOT).replace(' ', '-'));
    }

    public void sepeteEkle(String urun) {
        tikla(urunDugmesi("add-to-cart", urun));
        gorunur(urunDugmesi("remove", urun));
    }

    public String rozet() {
        return metin(ROZET);
    }

    public void sirala(String secenek) {
        new Select(gorunur(SIRALAMA)).selectByVisibleText(secenek);
    }

    public List<String> urunAdlari() {
        gorunur(URUN_ADI);
        return metinler(URUN_ADI);
    }

    public List<Double> urunFiyatlari() {
        gorunur(URUN_FIYATI);
        return metinler(URUN_FIYATI).stream().map(f -> Double.valueOf(f.replace("$", ""))).toList();
    }

    public void sepeteGit() {
        tikla(SEPET);
        adresiBekle("cart.html");
    }

    public void cikisYap() {
        tikla(MENU);
        tikla(CIKIS);
    }
}
