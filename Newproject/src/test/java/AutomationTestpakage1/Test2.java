package AutomationTestpakage1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Test2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("manikandan");
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("manikandan@gmil.com");
        driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("12334545666");
        driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("Perambalur and Tamil Nadu");

        //checkbox
        driver.findElement(By.xpath("//input[@id='male']")).click();


        //dayselects
         List<WebElement> days=driver.findElements(By.xpath("//div[@class='form-check form-check-inline']//label"));
         for (WebElement webElement:days){
             String select=webElement.getText();
             if(select.equals("Monday")|| select.equals("Friday")|| select.equals("Saturday")){

                 webElement.click();

             }

         }

         //select from coutry
       WebElement selectCountry= driver.findElement(By.xpath("//select[@id='country']"));
        Select  selectionOptions= new Select(selectCountry);
       List<WebElement> countCounty=selectionOptions.getOptions();
       System.out.println("countCounry: "+countCounty.size());
       for (WebElement webElement:countCounty){
           String va=webElement.getText();
           if(va.equals("India"))
           {
               webElement.click();
           }
       }

       //coller
        Select color=new Select(driver.findElement(By.xpath("//select[@id='colors']")));
                color.selectByVisibleText("Green");
        //sortaselist animal

       Select animal= new Select( driver.findElement(By.xpath("//select[@id='animals']")));
        animal.selectByValue("cat");
//Date Picker 1 (mm/dd/yyyy):
        driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("12/13/2019");

        //Date Picker 2 (dd/mm/yyyy) :

      WebElement dateField=  driver.findElement(By.id("txtDate"));
      dateField.click();

        WebElement yearDropdown= driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        Select yearSelect= new Select(yearDropdown);
        yearSelect.selectByVisibleText("2030");

        //month select
         WebElement monthDropdown=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
         Select monthSelect= new Select(monthDropdown);
         monthSelect.selectByValue("2");

         //days select
        WebElement day=driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='13']"));
        day.click();

        //Date Picker 3: (Select a Date Range)

        driver.findElement(By.xpath("//input[@id='start-date']")).sendKeys("12/12/2020");
        driver.findElement(By.xpath("//input[@id='end-date']")).sendKeys("15/10/2025");

        driver.findElement(By.xpath("//button[@class='submit-btn']")).click();


    }


}
