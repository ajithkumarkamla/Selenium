package AutomationTestpakage1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class test1 {
    public static void main(String[] args)
    {

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("mani");
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("mani@gmail.com");
        driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("1234567890");
        driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("perambalur and tamil nadu");

        driver.findElement(By.xpath("//input[@id='male']")).click();


        //days selected

             List<WebElement> days= driver.findElements(By.xpath("//div[@class='form-check form-check-inline']//label"));

             for(WebElement element:days)
             {
                String va=element.getText();
                if(va.equals("Monday")|| va.equals("Friday")){
                    element.click();
                }
             }

             WebElement selectCoutry=driver.findElement(By.xpath("//select[@id='country']"));
             Select seleteoptions=new Select(selectCoutry);
             List<WebElement> cs= seleteoptions.getOptions();
             System.out.println(cs.size());
             for(WebElement selectCo:cs)
             {
                 String va=selectCo.getText();
                 if(va.equals("India")){
                     selectCo.click();
                 }
             }


             // coller select

          Select collerselect= new Select(driver.findElement(By.xpath("//select[@id='colors']")));
             collerselect.selectByVisibleText("Red");


             Select animal=new Select(driver.findElement(By.xpath("//select[@id='animals']")));
             animal.selectByValue("dog");

            // Date Picker 1
          driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("10-23-2025");



      //date picker2

        WebElement dateField = driver.findElement(By.id("txtDate"));  // date input
        dateField.click();  // open the datepicker

        // Select Year
        WebElement yearDropdown = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        Select yearSelect = new Select(yearDropdown);
        yearSelect.selectByVisibleText("2025");

        // Select Month
        WebElement monthDropdown = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
        Select monthSelect = new Select(monthDropdown);
        monthSelect.selectByVisibleText("Nov");

        // Select Day
        WebElement day = driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='29']"));
        day.click();




        driver.findElement(By.xpath("//input[@id='start-date']")).sendKeys("10/12/2019");
        driver.findElement(By.xpath("//input[@id='end-date']")).sendKeys("10/12/2020");

        driver.findElement(By.xpath("//button[@class='submit-btn']")).click();













    }
}
