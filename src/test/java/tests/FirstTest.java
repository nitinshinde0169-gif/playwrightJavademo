package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTest extends BaseTest{
	@Test
	public void verifyTitle()
	{
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		System.out.println("This page title is  : " + page.title());
		
	}

}
