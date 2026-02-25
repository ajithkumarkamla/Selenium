package testingwebproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class HandleHiddenDropDown {
    public static void main(String[] args)
    {

        WebDriver driver=new ChromeDriver();
        driver.get("https://toolsqa.com/selenium-training?q=banner#enroll-form");
        driver.manage().window().maximize();

        //register steps

        driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("vijay");
        driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("kumar");
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("vijay@gmail.com");
        driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("9554454903");


        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("chennai");
        driver.findElement(By.xpath("//select[@id='country']")).click();
        driver.findElement(By.xpath("//textarea[@id='message']")).sendKeys("this selenium code and very eassy");
        driver.findElement(By.xpath("//button[.='Send']")).click();


        List<WebElement> options=driver.findElements(By.xpath("//select[@id='country']/option"));
        System.out.println("options size:"+options.size());

        //printing options
        for(WebElement option:options)
        {
            //System.out.println("option:"+option.getText());
            if(option.getText().equals("India"))
            {
                option.click();
                break;

            }


        }
    }

}
