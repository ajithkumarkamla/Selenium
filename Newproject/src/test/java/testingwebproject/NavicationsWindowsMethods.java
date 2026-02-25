package testingwebproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class NavicationsWindowsMethods {


    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[normalize-space()='Electronics']")).click();
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.google.com/");
        
       Set<String> windows=driver.getWindowHandles();

        List<String> widList= new ArrayList<>(windows);

          String parent= widList.get(0);
        String child= widList.get(1);



        driver.switchTo().window(child);
        System.out.println("parent is:"+driver.getTitle());

    }
}
