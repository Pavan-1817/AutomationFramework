package pageClass;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class AmazonPage {
	
	WebDriver driver;
	public AmazonPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[text()='Continue shopping']")
	WebElement continueShopping;
	
	@FindBy(id = "twotabsearchtextbox") 
	WebElement searchBox;
	
	@FindBy(xpath = "//h2[contains(@aria-label,'Galaxy S25 Ultra')]") 
	WebElement SamsungUltra;
	
	@FindBy(id = "add-to-cart-button")
	WebElement addToCart;
	
	@FindBy(name="proceedToRetailCheckout")
	WebElement proceedToCart;
	
	@FindBy(xpath="(//span[text()=' No Thanksed '])[1]")
	WebElement noThanks;
	
	@FindBy(xpath="//a[normalize-space(text())='Go to Cart']")
	WebElement cartButton;
	
	public void searchForSamsung() {
		//continueShopping.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(searchBox));
		searchBox.sendKeys("Galaxy S25 Ultra");
		searchBox.sendKeys(Keys.ENTER);

	}
	
	public void selectProduct() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(SamsungUltra));
		SamsungUltra.click();
	}
	
	public void addProductToCart() {
		addToCart.click();
	}
	
	public void goToCart() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(cartButton));
		cartButton.click();
	}
	
}
