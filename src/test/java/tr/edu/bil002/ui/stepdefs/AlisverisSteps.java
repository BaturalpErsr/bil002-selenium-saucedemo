package tr.edu.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Comparator;
import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.bil002.ui.destek.Tarayici;
import tr.edu.bil002.ui.pages.CartPage;
import tr.edu.bil002.ui.pages.CheckoutPage;
import tr.edu.bil002.ui.pages.ProductsPage;

public class AlisverisSteps {

    private static final double TOLERANS = 0.001;

    private final ProductsPage urunler;
    private final CartPage sepet;
    private final CheckoutPage odeme;

    public AlisverisSteps(Tarayici tarayici) {
        urunler = new ProductsPage(tarayici.driver());
        sepet = new CartPage(tarayici.driver());
        odeme = new CheckoutPage(tarayici.driver());
    }

    @Given("sepetime şu ürünleri ekledim:")
    public void urunleriEkledim(List<String> adlar) {
        adlar.forEach(urunler::sepeteEkle);
    }

    @When("sepetime gidersem")
    public void sepetimeGidersem() {
        urunler.sepeteGit();
    }

    @When("sepetten {string} ürününü çıkarırsam")
    public void urunuCikarirsam(String urun) {
        sepet.cikar(urun);
    }

    @When("ürünleri {string} seçeneğiyle sıralarsam")
    public void siralarsam(String secenek) {
        urunler.sirala(secenek);
    }

    @When("ödeme adımına geçersem")
    public void odemeyeGecersem() {
        urunler.sepeteGit();
        sepet.odemeyeGec();
    }

    @When("teslimat bilgisi olarak ad {string}, soyad {string}, posta kodu {string} girersem")
    public void teslimatBilgisiGirersem(String ad, String soyad, String postaKodu) {
        odeme.bilgileriGonder(ad, soyad, postaKodu);
    }

    @When("siparişi onaylarsam")
    public void siparisiOnaylarsam() {
        odeme.siparisiBitir();
    }

    @Then("sepet rozetinde {string} yazmalı")
    public void rozetteYazmali(String adet) {
        assertEquals(adet, urunler.rozet());
    }

    @Then("sepetimde yalnızca şu ürünler olmalı:")
    public void sepetteOlmali(List<String> beklenen) {
        assertEquals(beklenen, sepet.urunler());
    }

    @Then("fiyatlar {word} sırada listelenmeli")
    public void fiyatlarSirali(String yon) {
        List<Double> fiyatlar = urunler.urunFiyatlari();
        assertEquals(6, fiyatlar.size());
        assertEquals(sirala(fiyatlar, yon), fiyatlar);
    }

    @Then("ürün adları {word} sırada listelenmeli")
    public void adlarSirali(String yon) {
        List<String> adlar = urunler.urunAdlari();
        assertEquals(6, adlar.size());
        assertEquals(sirala(adlar, yon), adlar);
    }

    private static <T extends Comparable<T>> List<T> sirala(List<T> liste, String yon) {
        Comparator<T> artan = Comparator.naturalOrder();
        return liste.stream().sorted("artan".equals(yon) ? artan : artan.reversed()).toList();
    }

    @Then("ara toplam {string} dolar olmalı")
    public void araToplamOlmali(String beklenen) {
        assertEquals(Double.parseDouble(beklenen), odeme.araToplam(), TOLERANS);
    }

    @Then("genel toplam ara toplam ile verginin toplamına eşit olmalı")
    public void genelToplamTutarli() {
        assertTrue(odeme.vergi() > 0);
        assertEquals(odeme.araToplam() + odeme.vergi(), odeme.toplam(), TOLERANS);
    }

    @Then("{string} onayını görmeliyim")
    public void onayiGormeliyim(String mesaj) {
        assertEquals(mesaj, odeme.onayMesaji());
    }

    @Then("ödemede {string} uyarısını görmeliyim")
    public void odemeUyarisi(String mesaj) {
        assertEquals(mesaj, odeme.hataMesaji());
    }
}
