package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
	
	public static String path;
	public static Properties prop;
	
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	@BeforeSuite
	public static void setup() throws IOException {
		
		path = System.getProperty("user.dir");
		File config = new File(path + "/src/main/resources/config.properties");
		FileInputStream fis = new FileInputStream(config);
		prop = new Properties();
		prop.load(fis);
	}
	
	@BeforeMethod
	public static void browser() {
		driver.set(new ChromeDriver());
		driver.get().manage().window().maximize();
	}
	@AfterMethod
	public static void teardown() {
		driver.get().quit();
		driver.remove();
	}
}
