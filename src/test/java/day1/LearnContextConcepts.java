package day1;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LearnContextConcepts {
	
	@Test
	public void reg()
	{
		
		Playwright playwright = Playwright.create();
		
		LaunchOptions opt = new LaunchOptions();
		
		opt.setHeadless(false);
		
		Browser browser = playwright.chromium().launch(opt);
		
		BrowserContext firsttab = browser.newContext();
		
		Page newPage = firsttab.newPage();
		
		newPage.navigate("https://new.demozab.com/bitnexus/userpanel/signup");
		
		assertThat(newPage).hasTitle("BitNexus | Sign Up");
		
		BrowserContext secondtab = browser.newContext();
		
		Page NewPage2 = secondtab.newPage();
		
		NewPage2.navigate("https://zayro.io/");
		
		Locator textVerify = NewPage2.getByText("Zayro – The Power Behind Every Trade");
		
		assertThat(textVerify).isVisible();
		
		newPage.close();
		
		firsttab.close();
		
		NewPage2.close();
		
		secondtab.close();
		
		browser.close();
		
		playwright.close();
		
		
	}

}
