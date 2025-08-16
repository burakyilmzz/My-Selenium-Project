package TestProject;

import Utilities.TestBase;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SauceDemo extends TestBase {

    @Test
    public void test01() {

        //Chorem daki hatayi kaldirmak icin kullanilmistir.
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-infobars");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        // Şifre kaydetme ve uyarı pencerelerini kapat
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false); // Google şifre hizmeti
        prefs.put("profile.password_manager_enabled", false); // Chrome şifre yöneticisi
        options.setExperimentalOption("prefs", prefs);
        //Siteye git ve giris yap.
        driver.get("https://www.saucedemo.com/");
        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.id("password"));
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce" + Keys.ENTER);
        bekle(2);


        //TUm urunleri sepete ekler.
        List<WebElement> urunlerListesi = driver.findElements(By.xpath("//*[@class='btn btn_primary btn_small btn_inventory ']"));
        for (WebElement e : urunlerListesi) {
            e.click();
        }
        bekle(2);
        //Sepete gider/
        WebElement sepet = driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
        sepet.click();

        //Onceki sayfaya donup 1. 3. ve 5. urunu sepetten cikarsin.
        bekle(2);
        driver.navigate().back();
        int[] index = {0, 2, 4};
        for (int i : index) {
            if (i < urunlerListesi.size()) {
                urunlerListesi.get(i).click();


            }

        }


    }
}

