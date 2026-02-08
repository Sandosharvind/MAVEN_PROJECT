package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.SearchPageInterfaceElements;

public class SearchPage extends BaseClass implements SearchPageInterfaceElements{
	
	@FindBy(xpath=productCategory_Xpath)
	private WebElement productCategory;
	
	@FindBy(xpath=product_Xpath)
	private WebElement product;
	
	@FindBy(xpath=cart_Xpath)
	private WebElement cart;
	
	public SearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void SearchProduct()
	{
		click(productCategory);
		click(product);
		click(cart);
		acceptSimpleAlert();
	}
	

}
