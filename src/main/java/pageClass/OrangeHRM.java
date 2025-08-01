package pageClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OrangeHRM {
	WebDriver driver;
	public OrangeHRM(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(name="username")
	WebElement usernameElement;
	
	@FindBy(name="password")
	WebElement passwordElement;
	
	@FindBy(xpath="//button[contains(@class,'orangehrm-login-button')]")
	WebElement login;
	
	@FindBy(xpath="//h6[text()='Dashboard']")
	WebElement Dashboard;
	
	public void enterCredentials(String username, String password) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(usernameElement));
		
		usernameElement.sendKeys(username);
		passwordElement.sendKeys(password);
	}
	
	public void clickLogin() {
		login.click();		
	}
}
