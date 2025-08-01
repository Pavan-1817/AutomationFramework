package tests;
import java.time.Duration;

import org.testng.annotations.Test;

import base.BaseClass;
import pageClass.AmazonPage;
import pageClass.OrangeHRM;
import data.DataProviders;
public class AmazonTest extends BaseClass {
	
	
	AmazonPage amazon;
	OrangeHRM orange;
	
	@Test
	public void addProductToCart(){
		
		driver.get(prop.getProperty("url"));
		amazon = new AmazonPage(driver);
		try {
			Thread.sleep(Duration.ofSeconds(2));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		amazon.searchForSamsung();
		amazon.selectProduct();
		amazon.addProductToCart();
		amazon.goToCart();
		
	}
	
	@Test(dataProvider = "orange", dataProviderClass=DataProviders.class)
	public void orangeHRMTest(String username, String password) {
		driver.get(prop.getProperty("orangeHRM"));
		orange = new OrangeHRM(driver);
		orange.enterCredentials(username, password);
		orange.clickLogin();
	}
}
	
	

