package testingwebproject;

import jdk.jfr.SettingControl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class XpathAxes {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("D:\\selenium\\Newproject\\html\\index.html");

       //parent
        //driver.findElement(By.xpath("//label[text()='Full Name']/parent::div//input")).sendKeys("Daniel");
      //  driver.findElement(By.xpath("//input[@name='name']/parent::div//input")).sendKeys("Daniel");

      //  driver.findElement(By.xpath("//label[text()='Email']/preceding::input[1]")).sendKeys("33");

driver.findElement(By.xpath("//label[text()='Email']/ancestor::div[@class='input-group']/input")).sendKeys("mani@gmail.com");








       // driver.get("https://www.amazon.in/");

//           System.out.println(driver.getTitle());
//           System.out.println(driver.getCurrentUrl());
//           System.out.println(driver.getPageSource());


//           String  id=driver.getWindowHandle();//A826C8C9DE9120AC49FE66AA6933FC27,810968BB5A0DF84BB0B84CEB0A4C7C1E
//           System.out.println("getWindowHandle: "+id);

//              Set<String> getid= driver.getWindowHandles();
//              System.out.println(getid);
//              Thread.sleep(2000);
//          driver.findElement(By.linkText("Mobiles")).click();
//        driver.switchTo().newWindow(WindowType.TAB);
//          driver.get("https://www.amazon.com/");
//
//  Set<String> set = driver.getWindowHandles();
//    System.out.println(set);
//   // driver.close();
//        driver.quit();












    }
}
