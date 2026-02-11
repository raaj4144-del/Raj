package demoshop.qa.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	
private static ThreadLocal<WebDriver> tLDriver = new ThreadLocal<>();

public static WebDriver getDriver() {
	return tLDriver.get();
	
}

public static void inItDriver(String browser) {
	
	if (browser.equalsIgnoreCase("chrome")) {
		tLDriver.set(new ChromeDriver());
	} else if (browser.equalsIgnoreCase("firefox")) {
		tLDriver.set(new FirefoxDriver());
	} else if (browser.equalsIgnoreCase("edge")) {
		tLDriver.set(new EdgeDriver());
	}
}

public static void quiteBroswer() {
	getDriver().quit();
	tLDriver.remove();
	}
}

