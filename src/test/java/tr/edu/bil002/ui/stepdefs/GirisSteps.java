package tr.edu.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.bil002.ui.destek.Tarayici;
import tr.edu.bil002.ui.pages.LoginPage;
import tr.edu.bil002.ui.pages.ProductsPage;

public class GirisSteps {

    private final LoginPage giris;
    private final ProductsPage urunler;

    public GirisSteps(Tarayici tarayici) {
        giris = new LoginPage(tarayici.driver());
        urunler = new ProductsPage(tarayici.driver());
    }

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        giris.ac();
    }

    @Given("{string} kullanıcısıyla mağazaya girdim")
    public void magazayaGirdim(String kullanici) {
        giris.ac();
        giris.girisYap(kullanici, "secret_sauce");
        assertEquals("Products", urunler.baslik());
    }

    @When("{string} kullanıcı adı ve {string} parolasıyla giriş yaparsam")
    public void girisYaparsam(String kullanici, String parola) {
        giris.girisYap(kullanici, parola);
    }

    @When("giriş yapmadan ürünler sayfasını açarsam")
    public void urunlerSayfasiniAcarsam() {
        urunler.dogrudanAc();
    }

    @When("menüden çıkış yaparsam")
    public void cikisYaparsam() {
        urunler.cikisYap();
    }

    @Then("{string} başlıklı ürün listesini görmeliyim")
    public void urunListesiniGormeliyim(String baslik) {
        assertEquals(baslik, urunler.baslik());
    }

    @Then("girişte {string} uyarısını görmeliyim")
    public void uyariyiGormeliyim(String mesaj) {
        String gercek = giris.hataMesaji();
        assertTrue(gercek.contains(mesaj), () -> "Gerçekleşen mesaj: " + gercek);
    }

    @Then("giriş formunu yeniden görmeliyim")
    public void girisFormunuGormeliyim() {
        assertTrue(giris.girisDugmesiGorunuyor());
    }
}
