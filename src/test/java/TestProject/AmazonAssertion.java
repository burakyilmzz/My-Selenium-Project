package TestProject;

import Utilities.TestBase;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AmazonAssertion extends TestBase{

     /*
    1)https://amazon.com adresinegidin
    2)Aşağıdaki adları kullanarak 4 test metodu oluşturun ve gerekli testleriyapin
            ○ title Test  => Sayfa başlığının “Amazon” kelimesini icerip icermedigini test edin
            ○ image Test => Amazon resminin görüntülendiğini (isDisplayed()) test edin
            ○ Search Box 'in erisilebilir oldugunu test edin(isEnabled())
            ○ wrongTitleTest => Sayfa basliginin “amazon” icermedigini dogrulayin
     */

    @Test
    public void test01(){
        //Amazon sitesine git.
        driver.get("https://amazon.com");
//        WebElement continueButton = driver.findElement(By.className("a-button-text"));
//        continueButton.click();

        //○ title Test  => Sayfa başlığının “Amazon” kelimesini icerip icermedigini test edin
        String actualTitle = driver.getTitle();
        String expectedTitle = "Amazon";
        boolean iceriyorMu = actualTitle.contains(expectedTitle);
        Assert.assertTrue(iceriyorMu);

        //○ image Test => Amazon resminin görüntülendiğini (isDisplayed()) test edin
        WebElement amazonLogo = driver.findElement(By.id("nav-logo-sprites"));
        Assert.assertTrue(amazonLogo.isDisplayed());

        //○ Search Box 'in erisilebilir oldugunu test edin(isEnabled())
        WebElement aramaKutusu = driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
        Assert.assertTrue(aramaKutusu.isEnabled());

        //○ wrongTitleTest => Sayfa basliginin “amazon” icermedigini dogrulayin
        Assert.assertNotEquals("amazon",actualTitle);
    }
}
