package tests;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.BaseClass;
import data.DataProviders;
import pageClass.AmazonPage;
import pageClass.OrangeHRM;
public class AmazonTest extends BaseClass {
	
	
	AmazonPage amazon;
	OrangeHRM orange;
	
	@Test(invocationCount=1)
	public void addProductToCart(){
		
		BaseClass.driver.get().get((BaseClass.prop.getProperty("url")));
		amazon = new AmazonPage(BaseClass.driver.get());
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
		BaseClass.driver.get().get(BaseClass.prop.getProperty("orangeHRM"));
		orange = new OrangeHRM(BaseClass.driver.get());
		orange.enterCredentials(username, password);
		orange.clickLogin();
	}
}
	
	

