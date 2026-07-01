package day1;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.BrowserType.LaunchOptions;

public class RegisterWithMaximizebrowser {
	
	@Test
	public void maximizebrowser()
	{
		Playwright playwright = Playwright.create();
		
		LaunchOptions l = new LaunchOptions();
		
		l.setHeadless(false);
		
		List<String> arguments = Arrays.asList("--start-maximized", "--incognito", "--disable-notificatoin");
		
		l.setArgs(arguments);
		
		playwright.chromium().launch(l);
	}

}
