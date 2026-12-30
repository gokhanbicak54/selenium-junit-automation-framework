package tests.K20_Screenshots;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import utilities.ReusableMethods;
import utilities.TestBase_Each;

public class Q02a extends TestBase_Each {

    @Test
    public void test01() {

        // 1- testotomasyonu anasayfaya gidin.
        driver.get("https://testotomasyonu.com/");

        // 2- phone icin arama yapin.
        WebElement aramaKutusu = driver.findElement(By.xpath("//input[@id='global-search']"));
        aramaKutusu.sendKeys("phone" + Keys.ENTER);

        // 3- Arama sonucunda urun bulunabildigini test edin.
        WebElement urunSonucYazisi = driver.findElement(By.xpath("//span[@class='product-count-text']"));
        String urunSonucYazisiStr = urunSonucYazisi.getText();
        urunSonucYazisiStr = urunSonucYazisiStr.replaceAll("\\D", "");
        int urunSonucYazisiInt = Integer.parseInt(urunSonucYazisiStr);
        Assertions.assertNotEquals(0, urunSonucYazisiInt);

        // 4- Arama sonuc elementinin fotografini cekip, jpeg olarak kaydedin.
        ReusableMethods.wait(2);
        ReusableMethods.tarihliTumSayfaResimCek(driver, "30 Aralik1");
        ReusableMethods.tumSayfaResimCek(driver, "30 Aralik2");
    }
}