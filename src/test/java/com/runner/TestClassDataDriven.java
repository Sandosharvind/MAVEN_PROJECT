package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class TestClassDataDriven {
public static void main(String[] args)  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		
		String searchText = ReadExcelData.getParticluarRowData(0,0);
		
		driver.findElement(By.name("search_query")).sendKeys(searchText);
		
		driver.findElement(By.xpath("//button[@title='Search']")).click();
		
		//driver.findElement(By.name("email")).sendKeys(userName);
		
		//String password = ReadExcelData.getParticluarRowData(1,1);
		
		//driver.findElement(By.name("pass")).sendKeys(password);
		
		
	}

}
