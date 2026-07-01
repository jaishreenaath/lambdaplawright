package day1;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ZayroRegister {
	
	Playwright playwright;
	
	Browser browser;
	
	BrowserContext context;
	
	Page page;
	
	
	
	@BeforeTest
	public void setup()
	{
		playwright = Playwright.create();
		
		LaunchOptions launchopt = new LaunchOptions();
		
		launchopt.setHeadless(false);
		
		List<String> arguments = Arrays.asList("--start-maximized", "--disabled-notifications");
		
		launchopt.setArgs(arguments);
		
		Browser.NewContextOptions browserContextopt = new Browser.NewContextOptions();
		
		browserContextopt.setViewportSize(null);
		
		browser = playwright.chromium().launch(launchopt);
		
		context = browser.newContext(browserContextopt);

	}

	@Test
	public void register()
	{
		page = context.newPage();
		
		page.navigate("https://zayro.io/");

	}
	
	@AfterTest
	public void tear()
	{
		page.close();
		
		context.close();
		
		browser.close();
		
		playwright.close();
		
	}
	
	
	
}
