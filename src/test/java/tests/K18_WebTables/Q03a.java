package tests.K18_WebTables;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.ReusableMethods;
import utilities.TestBase_Each;

import java.util.List;

public class Q03a extends TestBase_Each {

    @Test
    public void test01() {

        // 1. “https://demoqa.com/webtables” sayfasina gidin.
        driver.get("https://demoqa.com/webtables");

        // 2. Headers da bulunan basliklari yazdirin.
        List<WebElement> headersElementList = driver.findElements(By.xpath("//th[@style]"));
        System.out.println("Basliklar: " + ReusableMethods.stringListeDondur(headersElementList));

        // 3. 3.sutunun basligini yazdirin.
        System.out.println("3.sutun basligi: " + headersElementList.get(2).getText());

        // 4. Tablodaki tum datalari yazdirin.
        List<WebElement> tumDatalarList = driver.findElements(By.xpath("//tr//td"));
        System.out.println("Tum datalar: " + ReusableMethods.stringListeDondur(tumDatalarList));

        // 5. Tabloda kac tane bos olmayan cell (data) oldugunu yazdirin.
        System.out.println("Toplam data sayisi: " + tumDatalarList.size());
        int sayac = 0;
        for (int i = 0; i < tumDatalarList.size(); i++) {
            String dataText = tumDatalarList.get(i).getText();
            if (!dataText.isEmpty())
                sayac++;
        }
        System.out.println("Dolu data sayisi: " + sayac);

        // 6. Tablodaki satir sayisini yazdirin.
        List<WebElement> satirSayisiList = driver.findElements(By.xpath("//tbody/tr"));
        System.out.println("Satir sayisi: " + satirSayisiList.size());

        // 7. Tablodaki sutun sayisini yazdirin.
        System.out.println("Sutun sayisi: " + headersElementList.size());

        // 8. Tablodaki 3.kolonu yazdirin.
        List<WebElement> ucuncuSutunList = driver.findElements(By.xpath("//tr//td[3]"));
        System.out.println("3.kolon: " + ReusableMethods.stringListeDondur(ucuncuSutunList));

        // 9. Tabloda "First Name" i Kierra olan kisinin Salary'sini yazdirin.
        for (int i = 1; i <= satirSayisiList.size(); i++) {
            String satirdakiSutun = getData(i, 1);
            if (satirdakiSutun.equalsIgnoreCase("Kierra")) {
                System.out.println("Kierra Salary: " + getData(i, 5));
            }
        }

        // 10. bir method olusturun, satir ve sutun sayisi girildiğinde datayi yazdirsin.
        System.out.println("1.satir, 4.sutun: " + getData(1, 4));
        System.out.println("2.satir, 3.sutun: " + getData(2, 3));
        System.out.println("3.satir, 2.sutun: " + getData(3, 2));
        System.out.println("3.satir, 1.sutun: " + getData(3, 1));
    }

    public String getData(int satirNo, int sutunNo) {

        String istenenData = "";
        String dinamikXpath = "//tr[" + satirNo + "]/td[" + sutunNo + "]";
        WebElement istenenHucreElementi = driver.findElement(By.xpath(dinamikXpath));
        istenenData = istenenHucreElementi.getText();
        return istenenData;
    }
}