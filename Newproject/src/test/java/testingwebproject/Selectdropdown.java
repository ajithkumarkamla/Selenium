package testingwebproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Selectdropdown {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

// Get all checkbox labels
        List<WebElement> options = driver.findElements(By.xpath("//div[@class='form-check form-check-inline']//label"));
        System.out.println("options size: " + options.size());

        for (WebElement op : options) {

            String day = op.getText();

            if (day.equals("Sunday") || day.equals("Thursday")) {
                op.click();  // label click → checkbox gets selected
            }
        }

    }
}
