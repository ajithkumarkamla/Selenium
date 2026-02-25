package testingwebproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Firstwebtesting {

    public static void main(String[] args)
    {
        WebDriver driver= new ChromeDriver();


        driver.get("https://www.amazon.in/");
        driver.findElement(By.name("field-keywords")).sendKeys("iphone");
//        driver.findElement(By.id("nav-search-submit-button")).click();
//       List<WebElement> links= driver.findElements(By.tagName("a"));
//       System.out.println("links: "+links.size());
//       List<WebElement>  links2=driver.findElements(By.className("nav-li"));
//       System.out.println("links2: "+links2.size());
       driver.findElement(By.partialLinkText("")).click();
  //driver.manage().window().maximize();
//   driver.manage().window().fullscreen();
//       driver.quit();
      // driver.close();
       // String title=driver.getTitle();
//        if(title.equals("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in"))
//        {
//          System.out.println("test passed")  ;
//        }
//        else {
//            System.out.println("test failed")  ;
//        }

    }

}
