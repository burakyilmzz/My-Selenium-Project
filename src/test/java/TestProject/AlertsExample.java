package TestProject;

import Utilities.TestBase;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class AlertsExample extends TestBase {

    @Test
    public void test01() throws InterruptedException {
        //Sayfaya git.
        driver.get("https://demoqa.com/alerts");

        //Alerti cikarmak icin buttona bas ve sonrasinda alerti kapat.
        WebElement ilkAlert = driver.findElement(By.xpath("//*[@id='alertButton'][1]"));
        ilkAlert.click();
        bekle(1);
        driver.switchTo().alert().accept();

        //2. alert dugmesine tikla 5 saniye beklesin ve sonrasinda kapat.
        WebElement ikinciAlert = driver.findElement(By.xpath("//button[@id='timerAlertButton']"));
        ikinciAlert.click();
        bekle(6);
        driver.switchTo().alert().accept();

        //3. alert icin butona tikla ve sonrasinda iki secenekten canceli sec.
        WebElement ucuncuAlert = driver.findElement(By.xpath("//*[@id='confirmButton']"));
        ucuncuAlert.click();
        driver.switchTo().alert().dismiss();

        //4. alert icin butona tikla ve sonrasinda metin kutucuguna "Websitelerini test etmeyi seviyorum." yaz.
        WebElement sonAlert = driver.findElement(By.xpath("//*[@id='promtButton']"));
        sonAlert.click();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Burak");
        alert.accept();

    }

}
