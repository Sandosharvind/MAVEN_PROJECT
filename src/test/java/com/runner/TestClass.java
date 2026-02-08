package com.runner;

import java.io.IOException;

import com.base.BaseClass;
import com.pageobjectmanager.PageObjectManager;
import com.utility.FileReaderManager;

public class TestClass extends BaseClass{
	public static void main(String ars[]) throws InterruptedException, IOException
	{
		
		launchBrowser(FileReaderManager.getDataProperty("browser"));
		launchURL(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		
		PageObjectManager.getPageObjectManager().getSearchPage().SearchProduct();
		
		PageObjectManager.getPageObjectManager().getCartPage().CartPageIn();
		
		PageObjectManager.getPageObjectManager().getAddressPage().AddressPageIn();
		
		browserTermination();
		
		//launchBrowser("chrome");
		//launchURL("https://www.google.com/");
		//WebElement element= driver.findElement(By.name("q"));
		//passInput(element, "Rose");
		//launchURL("https://letcode.in/dropdowns/");
		//WebElement element= driver.findElement(By.id("fruits"));
		//selectOptions(element,"index","1");
		//navigation("back");
		//navigation("refresh");
		//navigation("forward");
		//launchURL("https://letcode.in/alert/");
		//driver.findElement(By.id("accept")).click();
		//Thread.sleep(3000);
		//acceptSimpleAlert();
		//browserClose();
		//browserTermination();
		
		
	}

}
