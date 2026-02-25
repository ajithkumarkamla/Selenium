package testingwebproject;



import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class PracticeFormAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/2018/09/automation-form.html");

        // NAME
        driver.findElement(By.id("name")).sendKeys("Ajith");

        // EMAIL
        driver.findElement(By.id("email")).sendKeys("ajith@test.com");

        // PHONE
        driver.findElement(By.id("phone")).sendKeys("9876543210");

        // ADDRESS
        driver.findElement(By.id("textarea")).sendKeys("Perambalur, Tamil Nadu");

        // GENDER → Male
        driver.findElement(By.id("male")).click();

        // DAYS → Sunday & Thursday
        List<WebElement> days = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for (WebElement d : days) {
            String value = d.getAttribute("value");
            if (value.equals("sunday") || value.equals("thursday")) {
                d.click();
            }
        }

        // COUNTRY (Dropdown)
        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("United Kingdom");

        // COLORS (Listbox)
        Select colors = new Select(driver.findElement(By.id("colors")));
        colors.selectByVisibleText("Red");
        colors.selectByVisibleText("Blue");
        colors.selectByVisibleText("Green");

        // SORTED LIST
        Select sortedList = new Select(driver.findElement(By.id("animals")));
        sortedList.selectByVisibleText("Dog");
        sortedList.selectByVisibleText("Lion");

        // DATE PICKER 1
        driver.findElement(By.id("datepicker")).sendKeys("10/30/2025");

        // DATE PICKER 2
        WebElement d2 = driver.findElement(By.id("txtDate"));
        d2.clear();
        d2.sendKeys("11/11/2025");

        // DATE PICKER 3 → From
        driver.findElement(By.id("from")).sendKeys("01-01-2025");

        // DATE PICKER 3 → To
        driver.findElement(By.id("to")).sendKeys("12-01-2025");

        // SUBMIT BUTTON
        driver.findElement(By.xpath("//button[text()='Submit']")).click();

        System.out.println("Form Submitted Successfully!");
    }
}
