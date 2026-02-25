package testingwebproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Scanner;

public class Xpath {
    static int a=55;
     static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
show();
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.amazon.in/");
//        driver.manage().window().maximize();
////xpath with single attribute
//      driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in']")).sendKeys("phone");
//
//        xpath with multiple attribute
//        driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in'][@role='searchbox']")).sendKeys("phone");
//        xpath work with 'and' 'or' operators
//        driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in' and @role='searchbox']")).sendKeys("phone");
//        driver.findElement(By.xpath("//input[@placeholder='SearchAmazon.in' or @role='searchbox']")).sendKeys("phone");
//
//         xpath work with contains
//       boolean status= driver.findElement(By.xpath("//input[contains(@placeholder,'rc')]")).isDisplayed();
//       System.out.println(status);
//        xpath work with starts-with
//        driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("phone");
//        System.out.println(status2);
    }

    private static void show() {
        //Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age: ");
        int age= sc.nextInt();
    }
    private static  void show2(){
      //  Scanner sc2 = new Scanner(System.in);
        System.out.println("Enter the age: ");
        int age= sc.nextInt();
    }

}
