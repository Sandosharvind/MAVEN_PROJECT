package com.pageobjectmanager;

import com.pageobjectmodel.AddressPage;
import com.pageobjectmodel.CartPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private static PageObjectManager pageObjectManager;
	private FileReaderManager fileReader;
	private LoginPage loginPage;
	private SearchPage searchPage;
	private CartPage cartPage;
	private AddressPage addressPage;
 
	public FileReaderManager getFileReader() {
		if (fileReader== null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
		
	}	
	
	
	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager== null) {
 
			pageObjectManager = new PageObjectManager();
 
		}
		return pageObjectManager;
				
	}
	
	public LoginPage getLoginPage() {
		if (loginPage==null) {
			loginPage= new LoginPage();
 
		}
		return loginPage;
					
	}
	
	public SearchPage getSearchPage() {
		if (searchPage==null) {
			searchPage= new SearchPage();
			
		}
		return searchPage;
		
	}
	
	public CartPage getCartPage() {
		if(cartPage==null) {
			cartPage=new CartPage();
		}
		return cartPage;
		
	}
	
	public AddressPage getAddressPage() {
		if(addressPage==null) {
			addressPage=new AddressPage();
		}
		return addressPage;
	}


	
	

}
