//package testingwebproject;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class TagcssSelectors {
//    public static void main(String[] args)
//    {
//
//        WebDriver driver= new ChromeDriver();
//        driver.get("https://www.amazon.in/");
//        driver.manage().window().maximize();
//
//      //  driver.findElement(By.cssSelector("input#twotabsearchtextbox")).sendKeys("headphones");
//       // driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("headphones");
//        //driver.findElement(By.cssSelector("input.nav-input")).sendKeys("computers");
//       // driver.findElement(By.cssSelector(".nav-input")).sendKeys("phone");
//
//      //  driver.findElement(By.cssSelector("input[placeholder='Search Amazon.in']")).sendKeys("phone");
//      //  driver.findElement(By.cssSelector("[role='searchbox']")).sendKeys("phone");
//       driver.findElement(By.cssSelector("input.nav-input[aria-label='Search Amazon.in']")).sendKeys("phone");
//        driver.findElement(By.cssSelector(".nav-input[aria-label='Search Amazon.in']")).sendKeys("phone");
//       // driver.close();
//
//
//
//    }
//}
