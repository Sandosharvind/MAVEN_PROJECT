package com.base;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



public abstract class BaseClass {
	
	public static WebDriver driver;
	
	protected static void launchBrowser(String browserName)
	{
	try {
		if (browserName.equalsIgnoreCase("Chrome")) {
			driver =new ChromeDriver();
		}
		else if (browserName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else if (browserName.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Browser launch");
		
	}
	driver.manage().window().maximize();
	}
	
	
	protected static void launchURL(String URL)
	{
	try {
		driver.get(URL);
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During URL launch");
		
	}
	}
	
	protected static void browserTermination()
	{
	try {
		driver.quit();
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Browser Termination");
		
	}
	}
	
	protected static void browserClose()
	{
	try {
		driver.close();
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Browser Close");
		
	}
	}
	
	protected static void passInput(WebElement element,String input)
	{
	try {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		element.sendKeys(input);
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Input");
		
	}
	}


	protected static void click(WebElement element)
	{
	try {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		element.click();
		
	} catch (Exception e) {
		e.printStackTrace();
		Assert.fail("Error: Occured During Click");
		
	}
	}
	
	protected static void selectOptions(WebElement element, String type, String value)
	{
	try {
		Select select=new Select(element);
		if (type.equalsIgnoreCase("text")) {
			select.selectByVisibleText(value);
		}
		else if (type.equalsIgnoreCase("index")) {
			select.selectByIndex(Integer.parseInt(value));
		}
		else if (type.equalsIgnoreCase("value")) {
			select.selectByValue(value);
		}
		
	} catch (Exception e) {
		Assert.fail("Error: Occured Drop Down Selection");
		
	}
	}
	
	protected static String getText(WebElement element) {
		 
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(element));
 
			String text =element.getText();
			System.out.println("Text:" + text);
			return text;
 
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("ERROR : OCCUR DURING GET TEXT");
		}
		return null;
 
	}
	
	protected static void navigation(String type)
	{
	try {
		if (type.equalsIgnoreCase("back")) {
		driver.navigate().back();
		}
		else if (type.equalsIgnoreCase("forward")) {
			driver.navigate().forward();
		}
		else if (type.equalsIgnoreCase("refresh")) {
			driver.navigate().refresh();
		}
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Navigation");
		
	}
	}
	
	protected static void getTitle() 
	{ 
		try {
			String title = driver.getTitle();
			System.out.println("Get Title :" + "title");
		} catch (Exception e) {
			Assert.fail("ERROR : OCCUR DURING GET ");
		}
	}
	
	
	protected static void deSelectOptions(WebElement element, String type, String value)
	{
	try {
		Select select=new Select(element);
		if (type.equalsIgnoreCase("text")) {
			select.deselectByVisibleText(value);
		}
		else if (type.equalsIgnoreCase("index")) {
			select.deselectByIndex(Integer.parseInt(value));
		}
		else if (type.equalsIgnoreCase("value")) {
			select.deselectByValue(value);
		}
		
	} catch (Exception e) {
		Assert.fail("Error: Occured Drop Down Deselection");
		
	}
	}
	
	protected static String acceptSimpleAlert() {
		 try {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		        wait.until(ExpectedConditions.alertIsPresent());

		        String alertText = driver.switchTo().alert().getText();
		        System.out.println("Alert message: " + alertText);
		        driver.switchTo().alert().accept();
		        return alertText;

		    } catch (org.openqa.selenium.TimeoutException e) {
		        System.out.println("No alert appeared.");
		        return null;

		    } catch (Exception e) {
		        e.printStackTrace();
		        Assert.fail("ERROR: OCCURRED DURING ALERT HANDLING");
		        return null;
		    }
		}
	
	
	protected static void acceptConfirmAlert()
	{
	try {
		driver.switchTo().alert().accept();
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Confirm Alert");
		
	}
	}
	
	protected static void dismissConfirmAlert()
	{
	try {
		driver.switchTo().alert().dismiss();
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Dismiss Alert");
		
	}
	}
	
	protected static void handlePromptAlert(String value)
	{
	try {
		driver.switchTo().alert().sendKeys(value);
		driver.switchTo().alert().accept();
		
	} catch (Exception e) {
		Assert.fail("Error: Occured During Handling Alert");
		
	}
	}
	
	protected static void WaitToSee() {
	    try {
	        Thread.sleep(7000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	}
	
	protected static void windowsHandle(int num) {
		try {
			List<String> allwindow=new ArrayList<String>(driver.getWindowHandles());
			driver.switchTo().window(allwindow.get(num));
		} catch (Exception e) {
			Assert.fail("Error: Occured During Windows Handling");
		}
 
	}
	
	protected static void switchToFrameById(String frameId) {
		try {
			driver.switchTo().frame(frameId);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURRED WHILE SWITCHING FRAME BY ID");
		}
	}
 
	protected static void switchToFrameByName(String frameName) {
		try {
			driver.switchTo().frame(frameName);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURRED WHILE SWITCHING FRAME BY NAME");
		}
	}
 
	protected static void switchToFrameByIndex(int index) {
		try {
			driver.switchTo().frame(index);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURRED WHILE SWITCHING FRAME BY INDEX");
		}
	}
 
	protected static void switchToFrameByElement(WebElement frameElement) {
		try {
			driver.switchTo().frame(frameElement);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURRED WHILE SWITCHING FRAME BY WEBELEMENT");
		}
	}
	protected static void switchToDefaultContent() {
		try {
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURRED WHILE SWITCHING TO DEFAULT CONTENT");
		}
	}
	
	protected static void takeScreenshot(String fileName) {
	    try {
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File("screenshot/" + fileName + ".png");
	        FileUtils.copyFile(src, dest);
	    } catch (Exception e) {
	        e.printStackTrace();
	        Assert.fail("ERROR OCCURRED DURING SCREENSHOT");
	    }
	}
}



