package tests;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class AdminPage extends BaseTest {
	 @Test
	  void test() {
	    page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin")).click();
	    page.getByRole(AriaRole.TEXTBOX).nth(1).click();
	    page.getByRole(AriaRole.TEXTBOX).nth(1).fill("admin");
	    page.locator(".oxd-icon.bi-caret-down-fill.oxd-select-text--arrow").first().click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Admin")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).fill("Ni");
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("aniket Ashok patil")).nth(1).click();
	    page.locator("div:nth-child(4) > .oxd-input-group > div:nth-child(2) > .oxd-select-wrapper > .oxd-select-text > .oxd-select-text--after > .oxd-icon").click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Enabled")).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
	    //page.getByText("No Records Found").click();
	    //assertThat(page.locator("#app")).containsText("No Records Found");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Reset")).click();
	    page.getByRole(AriaRole.TEXTBOX).nth(1).click();
	    page.getByRole(AriaRole.TEXTBOX).nth(1).fill("admin");
	    page.getByRole(AriaRole.TEXTBOX).nth(1).press("Tab");
	    page.getByRole(AriaRole.LISTBOX).getByText("Admin").click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).fill("demo");
	   // page.getByText("Demo Open Source").click();
	    page.locator("div:nth-child(4) > .oxd-input-group > div:nth-child(2) > .oxd-select-wrapper > .oxd-select-text > .oxd-select-text--after > .oxd-icon").click();
	    page.getByRole(AriaRole.LISTBOX).getByText("Enabled").click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
	    //assertThat(page.getByRole(AriaRole.TABLE)).containsText("Admin");
	    page.getByRole(AriaRole.TABLE).getByText("Demo Source").click();
	    //assertThat(page.getByRole(AriaRole.TABLE)).containsText("Demo Source");
	    //assertThat(page.getByRole(AriaRole.TABLE)).containsText("Enabled");
	    page.getByRole(AriaRole.BUTTON).filter(new Locator.FilterOptions().setHasText(Pattern.compile("^$"))).nth(4).click();
	    page.locator("form").getByText("Admin").click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
	    page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Admin$"))).nth(3).click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("ESS")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
	    page.getByText("Enabled").click();
	    page.getByText("Disabled").click();
	    page.getByRole(AriaRole.TEXTBOX).nth(2).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	  }

}
