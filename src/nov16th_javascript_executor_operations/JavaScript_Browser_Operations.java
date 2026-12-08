package nov16th_javascript_executor_operations;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_Browser_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Type cast WebDriver into JavascriptExecutor to execute JavaScript code
		JavascriptExecutor js = (JavascriptExecutor)driver;
		 // Open Amazon website using JavaScript
		js.executeScript("window.location='https://amazon.in'");
		Thread.sleep(3000);
		// Get the title of the current web page using JavaScript
		String pageTitle = js.executeScript("return document.title").toString();
		System.out.println(pageTitle);
		System.out.println(pageTitle.length());
		Thread.sleep(2000);
		// Get the complete URL of the current web page using JavaScript
		String pageURL = js.executeScript("return document.URL").toString();
		System.out.println(pageURL);
		System.out.println(pageURL.length());
		Thread.sleep(2000);
		 // Get the domain name of the current web page using JavaScript
		String domain = js.executeScript("return document.domain").toString();
		System.out.println(domain);
		System.out.println(domain.length());
		Thread.sleep(2000);
		driver.quit();
	}
}
