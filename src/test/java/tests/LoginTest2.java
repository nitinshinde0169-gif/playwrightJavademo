package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest{
	@Test
	  public void loginTest1() {
		test.info("navigate to  login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		LoginPage loginpage= new LoginPage(page);
		HomePage homepage= new HomePage(page);
		test.info("Adding username & password");
		loginpage.login("Admin", "admin123");
		test.info("click on the time link ");
		homepage.clickTimeLink();
		test.info("all test are complted...");
		
	  }
	@Test
	public void loginTest2() {
		test.info("Skip test ");
		throw new SkipException("Skipping this test ");
		
	  }
	@Test
	 public void loginTest3() {
			test.info("navigate to  login page");
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			LoginPage loginpage= new LoginPage(page);
			HomePage homepage= new HomePage(page);
			test.info("Adding username & password");
			loginpage.login("Admin", "admin1");
			test.info("click on the time link ");
			homepage.clickTimeLink();
			test.info("all test are complted...");
			
		  }
	@Test
	 public void loginTest4() {
			test.info("navigate to  login page");
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			LoginPage loginpage= new LoginPage(page);
			HomePage homepage= new HomePage(page);
			test.info("Adding username & password");
			loginpage.login("Admin", "admin1");
			test.info("click on the time link ");
			homepage.clickTimeLink();
			test.info("all test are complted...");
			
		  }
}
