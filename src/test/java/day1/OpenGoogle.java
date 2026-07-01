package day1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class OpenGoogle {
	
	public static void main(String[] args) {
		
		
		Playwright playwright = Playwright.create();
		
		LaunchOptions options = new LaunchOptions();
		
		options.setHeadless(false);
		
		Browser browser = playwright.chromium().launch(options);
		
		Page page = browser.newPage();
		
		page.navigate("https://zayro.io/signup");
		
	}

}
