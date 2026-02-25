package testingwebproject;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ConditionalMethods {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
     //   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.amazon.in/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

       // driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");


       //Thread.sleep(3000);
       //

//


//        WebElement image= driver.findElement(By.xpath("//img[@src='/web/images/ohrm_branding.png?v=1721393199309']"));
//        System.out.println("image: "+image.isDisplayed());
//        //isDisplayed
//
////        WebElement image= driver.findElement(By.xpath("//img[@src='/web/images/ohrm_branding.png?v=1721393199309']"));
////        System.out.println("image: "+image.isDisplayed());
////        //isEnabled()
////        Boolean status=driver.findElement(By.xpath("//img[@src='/web/images/ohrm_branding.png?v=1721393199309']")).isEnabled();
////        System.out.println("status: "+status);
//
//        WebElement male=driver.findElement(By.xpath("//input[@id='gender-male']"));
//        //WebElement female=driver.findElement(By.xpath("//input[@id='gender-female']"));
//        male.click();
//       // female.click();
//        System.out.println("male:"+male.isSelected());//true
//
//        //System.out.println("female:"+female.isSelected());//false
//       // driver.close();







    }

}
