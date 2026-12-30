package tests.K18_WebTables;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.ReusableMethods;
import utilities.TestBase_Each;

import java.util.List;

public class Q02a extends TestBase_Each {

    @Test
    public void test01() {

        // 1. “https://testotomasyonu.com/webtables2” sayfasina gidin.
        driver.get("https://testotomasyonu.com/webtables2");

        // 2. Headers da bulunan basliklari yazdirin.
        List<WebElement> headersElementList = driver.findElements(By.xpath("//div[@role='hrow']/div[@role='hdata']"));
        System.out.println("Basliklar: " + ReusableMethods.stringListeDondur(headersElementList));

        // 3. 3.sutunun basligini yazdirin.
        System.out.println("3.sutun basligi: " + headersElementList.get(2).getText());

        // 4. Tablodaki tum datalari yazdirin.
        List<WebElement> tabloElementList = driver.findElements(By.xpath("//div[@role='trow']/div[@role='tdata']"));
        System.out.println("Tablodaki tum datalar: " + ReusableMethods.stringListeDondur(tabloElementList));

        // 5. Tabloda kac tane cell (data) oldugunu yazdirin.
        System.out.println("Data sayisi: " + tabloElementList.size());

        // 6. Tablodaki satir sayisini yazdirin.
        List<WebElement> satirSayisiElementList = driver.findElements(By.xpath("//div[@role='trow']"));
        System.out.println("Satir sayisi: " + satirSayisiElementList.size());

        // 7. Tablodaki sutun sayisini yazdirin.
        System.out.println("Sutun sayisi: " + headersElementList.size());

        // 8. Tablodaki 3.kolonu yazdirin.
        List<WebElement> ucuncuKolonElementList = driver.findElements(By.xpath("//div[@role='trow']/div[@role='tdata'][3]"));
        System.out.println("3.kolon datalar: " + ReusableMethods.stringListeDondur(ucuncuKolonElementList));

        // 9. Tabloda " Category" si Furniture olan urunun fiyatini yazdirin.
        for (int i = 1; i < satirSayisiElementList.size(); i++) {
            String satirdakiSutun = getData(i, 2);
            if (satirdakiSutun.equalsIgnoreCase("Furniture")) {
                System.out.println("Urun fiyati: " + getData(i, 3));
            }
        }

        // 10. Bir method olusturun, Test sayfasindan satir ve sutun verildiginde datayi yazdirsin.
        System.out.println("=========================================");
        System.out.println("1.satir, 4.sutun: " + getData(1, 4));
        System.out.println("2.satir, 3.sutun: " + getData(2, 3));
        System.out.println("3.satir, 2.sutun: " + getData(3, 2));
        System.out.println("4.satir, 1.sutun: " + getData(4, 1));

    }

    public String getData(int satirNo, int sutunNo) {

        String istenenData = "";
        String dinamikXpath = "//div[@role='trow'][" + satirNo + "]/div[@role='tdata'][" + sutunNo + "]";
        WebElement istenenHucreElementi = driver.findElement(By.xpath(dinamikXpath));
        istenenData = istenenHucreElementi.getText();
        return istenenData;
    }
}