package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	private Page page;
	private final String usernameTextbox="//input[@name=\"username\"]";
	private final String passwordTestbox="//input[@name=\"password\"]";
	private final String loginbutton="//button[@type=\"submit\"]";
	
	public LoginPage(Page page)
	{
		this.page=page;
	}
	public void login(String username, String password)
	{
	
		page.fill(usernameTextbox, username);
		
		page.fill(passwordTestbox, password);
		page.click(loginbutton);
	}
	

}
