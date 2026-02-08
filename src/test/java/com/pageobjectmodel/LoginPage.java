package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;


public class LoginPage extends BaseClass implements LoginPageInterfaceElements {
	
	@FindBy(xpath= login_Xpath)
	private WebElement login;
	@FindBy(id = username_id)
	private WebElement username;
	@FindBy(css = password_css)
	private WebElement password;
	@FindBy(xpath=signin_Xpath)
	private WebElement signin;
	@FindBy(id=title_id)
	private WebElement title;

 
	public LoginPage() {
		PageFactory.initElements(driver, this);
			}
 
	public void validLogin() throws InterruptedException, IOException {
		click(login);
		passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
		passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
		click(signin);
		WaitToSee();
		getText(title);
		takeScreenshot("Login_SS");
	}

	

}
