package tr.edu.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme akışı: teslimat bilgileri, sipariş özeti ve onay ekranı. */
public class CheckoutPage extends BasePage {

    private static final By AD = veri("firstName");
    private static final By SOYAD = veri("lastName");
    private static final By POSTA_KODU = veri("postalCode");
    private static final By DEVAM = veri("continue");
    private static final By HATA = veri("error");
    private static final By ARA_TOPLAM = veri("subtotal-label");
    private static final By VERGI = veri("tax-label");
    private static final By TOPLAM = veri("total-label");
    private static final By BITIR = veri("finish");
    private static final By ONAY = veri("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void bilgileriGonder(String ad, String soyad, String postaKodu) {
        yaz(AD, ad);
        yaz(SOYAD, soyad);
        yaz(POSTA_KODU, postaKodu);
        tikla(DEVAM);
    }

    public String hataMesaji() {
        return metin(HATA);
    }

    public double araToplam() {
        return tutar(ARA_TOPLAM);
    }

    public double vergi() {
        return tutar(VERGI);
    }

    public double toplam() {
        return tutar(TOPLAM);
    }

    private double tutar(By konum) {
        String metin = metin(konum);
        return Double.parseDouble(metin.substring(metin.indexOf('$') + 1));
    }

    public void siparisiBitir() {
        tikla(BITIR);
        adresiBekle("checkout-complete.html");
    }

    public String onayMesaji() {
        return metin(ONAY);
    }
}
