package nov16th_javascript_executor_operations;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_HRM_Login_Validation {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		 // Type cast WebDriver into JavascriptExecutor to execute JavaScript code
		JavascriptExecutor js =(JavascriptExecutor)driver;
		// Open OrangeHRM website using JavaScript
		js.executeScript("window.location ='http://orangehrm.qedgetech.com/'");
		Thread.sleep(5000);
		// Enter the user name into the user name field using JavaScript
		js.executeScript("document.querySelector(\"#txtUsername\").value='Admin7'");
		Thread.sleep(2000);
		// Enter the password into the password field using JavaScript
		js.executeScript("document.querySelector(\"#txtPassword\").value='Qedge123!@#'");
		Thread.sleep(2000);
		 // Click the Login button using JavaScript
		js.executeScript("document.querySelector(\"#btnLogin\").click()");
		Thread.sleep(5000);
		// Store the expected text to validate successful login
		String expected = "dashboard";
		// Get the current web page URL using JavaScript
		String actual = js.executeScript("return document.URL").toString();
		 // Check whether the actual URL contains the expected text
		if(actual.contains(expected))
		{
			 // Print the login success message
			System.out.println("Login Success "+expected+"   "+actual);
		}
		else
		{
			// Get the login error message from the web page
			String error = js.executeScript("return document.querySelector('#spanMessage').innerHTML").toString();
			 // Print the error message and actual URL
			System.out.println(error+"  "+actual);
		}
		 // Close the browser
		driver.quit();
	}

}
