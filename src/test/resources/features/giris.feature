# language: tr
Özellik: Mağazaya giriş ve çıkış
  Yalnızca kayıtlı ve kilitli olmayan kullanıcılar ürünleri görebilir

  Senaryo: Kayıtlı kullanıcı giriş yapar
    Diyelim ki giriş sayfasındayım
    Eğer ki "standard_user" kullanıcı adı ve "secret_sauce" parolasıyla giriş yaparsam
    O zaman "Products" başlıklı ürün listesini görmeliyim

  Senaryo taslağı: Hatalı bilgilerle giriş reddedilir
    Diyelim ki giriş sayfasındayım
    Eğer ki "<kullanıcı>" kullanıcı adı ve "<parola>" parolasıyla giriş yaparsam
    O zaman girişte "<uyarı>" uyarısını görmeliyim

    Örnekler:
      | kullanıcı       | parola       | uyarı                              |
      | locked_out_user | secret_sauce | this user has been locked out      |
      | standard_user   | yanlis       | Username and password do not match |
      |                 | secret_sauce | Username is required               |
      | standard_user   |              | Password is required               |

  Senaryo: Giriş yapmadan ürünler görülemez
    Diyelim ki giriş sayfasındayım
    Eğer ki giriş yapmadan ürünler sayfasını açarsam
    O zaman girişte "You can only access '/inventory.html' when you are logged in" uyarısını görmeliyim

  Senaryo: Kullanıcı çıkış yapar
    Diyelim ki "standard_user" kullanıcısıyla mağazaya girdim
    Eğer ki menüden çıkış yaparsam
    O zaman giriş formunu yeniden görmeliyim
