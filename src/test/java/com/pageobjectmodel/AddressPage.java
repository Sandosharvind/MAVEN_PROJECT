package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.AddressPageInterfaceElements;

public class AddressPage extends BaseClass implements AddressPageInterfaceElements {
	
	@FindBy(id=name_id)
	private WebElement name;
	
	@FindBy(id=country_id)
	private WebElement country;
	
	@FindBy(id=city_id)
	private WebElement city;
	
	@FindBy(id=creditCard_id)
	private WebElement card;
	
	@FindBy(id=month_id)
	private WebElement month;
	
	@FindBy(id=year_id)
	private WebElement year;
	
	@FindBy(xpath=purchase_Xpath)
	private WebElement purchase;
	
	@FindBy(xpath=confirmation_Xpath)
	private WebElement confirmation;
	
	@FindBy(xpath=orderDetails_Xpath)
	private WebElement orderDetails;
	
	
	public AddressPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void AddressPageIn()
	{
		passInput(name, "Sandosh");
		passInput(country, "India");
		passInput(city, "Chennai");
		passInput(card, "1234567890123456");
		passInput(month, "March");
		passInput(year, "2026");
		click(purchase);
		getText(confirmation);
		getText(orderDetails);
		takeScreenshot("Orders");
		
	}
	
	

}
