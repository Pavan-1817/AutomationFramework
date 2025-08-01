package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	public static String path;
	public static Properties prop;
	
	
	@BeforeSuite
	public void setup() throws IOException {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		path = System.getProperty("user.dir");
		File config = new File(path + "/src/main/resources/config.properties");
		FileInputStream fis = new FileInputStream(config);
		prop = new Properties();
		prop.load(fis);
		
		
	}
	
	@AfterSuite
	public void teardown() {
		driver.quit();
	}
}
