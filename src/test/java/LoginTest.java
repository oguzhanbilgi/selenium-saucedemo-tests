import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void gecerliGirisTesti() {
        // 1. Chrome tarayıcısını başlat
        WebDriver driver = new ChromeDriver();

        // 2. SauceDemo login sayfasını aç
        driver.get("https://www.saucedemo.com");

        // 3. Kullanıcı adı kutusunu bul ve yaz
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        // 4. Şifre kutusunu bul ve yaz
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        // 5. Login butonuna tıkla
        driver.findElement(By.id("login-button")).click();

        // 6. DOĞRULAMA: giriş başarılıysa URL "inventory.html" içermeli
        String mevcutUrl = driver.getCurrentUrl();
        Assert.assertTrue(mevcutUrl.contains("inventory.html"),
                "Giris basarisiz: beklenen inventory sayfasi acilmadi");

        // 7. Tarayıcıyı kapat
        driver.quit();
    }
    @Test
    public void yanlisSifreTesti() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("yanlis_sifre");
        driver.findElement(By.id("login-button")).click();

        // Hata mesajını bul ve metnini al
        String hataMesaji = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        // DOĞRULAMA: beklenen hata metni çıkmalı
        Assert.assertTrue(hataMesaji.contains("do not match"),
                "Beklenen hata mesaji cikmadi. Gelen: " + hataMesaji);

        driver.quit();
    }

    @Test
    public void bosAlanTesti() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com");

        // İkisini de boş bırak, direkt login'e bas
        driver.findElement(By.id("login-button")).click();

        String hataMesaji = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        Assert.assertTrue(hataMesaji.contains("Username is required"),
                "Beklenen hata mesaji cikmadi. Gelen: " + hataMesaji);

        driver.quit();
    }
}