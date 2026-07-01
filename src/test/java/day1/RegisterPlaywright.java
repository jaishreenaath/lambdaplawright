package day1;

import org.testng.annotations.Test;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class RegisterPlaywright {
	
	@Test
	public void register()
	{
		Playwright playwright = Playwright.create();
		
		LaunchOptions o = new LaunchOptions();
		
		o.setHeadless(false);
		
		Browser browser = playwright.chromium().launch(o);
		
		Page page = browser.newPage();
		
		page.navigate("https://new.demozab.com/bitnexus/userpanel/signup");
		
		Locator username = page.locator("//input[@id='username']");
		
		username.fill("jaishreenaatth");
		
		Locator email = page.locator("//input[@id='email']");
		
		email.fill("jai@mailinator.com");
		
		Locator password = page.locator("//input[@id='password']");
		
		password.fill("Shree@123");
		
		Locator cpass = page.locator("//input[@id='confirmpassword']");
		
		cpass.fill("Shree@123");
		
		Locator checkbox = page.locator("//input[@type='checkbox']");
		
		checkbox.click();
		
		assertThat(page).hasTitle("BitNexus | Sign Up");
		
		page.close();
		
		browser.close();
		
		playwright.close();
		
	}

}
