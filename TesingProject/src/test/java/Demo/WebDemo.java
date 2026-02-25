package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class WebDemo {

    public  static  void main(String[] args)
    {

        ChromeDriver driver =new ChromeDriver();
      driver.get("http://amazon.in/");
      String title=driver.getTitle();
//driver.findElement(By.id("search"));
       List<WebElement> links= driver.findElements(By.tagName("a"));
       System.out.println(links.size());

       List<WebElement> cl= driver.findElements(ByClassName("nav-li"));

       driver.findElement(By.name("field-keywords")).sendKeys("phone");

        driver.findElement(By.id("nav-search-submit-button")).click();
//      if(title.equals("Your Store"))
//      {
//        System.out.println("test pase");
//
//      }
//      else {
//          System.out.println("test file");
//      }


    }
}
