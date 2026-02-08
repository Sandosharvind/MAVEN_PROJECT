package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.CartPageInterfaceElements;

public class CartPage extends BaseClass implements CartPageInterfaceElements{
	@FindBy(id=finalCart_id)
	private WebElement finalCart;
	
	@FindBy(xpath=placeOrder_Xpath)
	private WebElement placeOrder;
	
	public CartPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void CartPageIn() {
		click(finalCart);
		WaitToSee();
		takeScreenshot("Cart_Added");
		click(placeOrder);
		
	}
	
	
	
}
