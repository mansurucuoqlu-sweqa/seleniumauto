package com.example.test.java;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class testSelenium {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello, Selenium!");
WebDriver safari = new ChromeDriver();
safari.get("https://www.instagram.com/driventocode");
Thread.sleep(5000);
safari.quit();

    }
}
