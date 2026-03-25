package com.rvz.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class SoftwareTestingBackEndApplicationTests{

	private WebDriver webDriver;
	@BeforeAll
	public void setupWebDriver()
	{
		webDriver=new ChromeDriver();
	}
	
	@Test
	public void testBusPageLoad()
	{
		String url="http://localhost:5173";
		webDriver.get(url);
		assertEquals(url,webDriver.getCurrentUrl());
	}
	

}
