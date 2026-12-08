package nov16th_javascript_executor_operations;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_Scrolling_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Type cast WebDriver into JavascriptExecutor to execute JavaScript code
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.location='https://amazon.in'");
		Thread.sleep(5000);
		// Scroll the web page from the current position to the bottom
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		// Scroll the web page to the top
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		Thread.sleep(3000);
		// Scroll the web page down by 400 pixels from the current position
		js.executeScript("window.scrollBy(0,400)");
		Thread.sleep(3000);
		driver.quit();

	}

}
