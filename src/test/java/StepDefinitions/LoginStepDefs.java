package StepDefinitions;

import java.time.Duration;


import base.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageClass.AmazonPage;



public class LoginStepDefs  {
	
	AmazonPage amazon;
	
	
	@Given("The user is on amazon page")
	public void the_user_is_on_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		BaseClass.driver.get().get(BaseClass.prop.getProperty("url"));
		amazon = new AmazonPage(BaseClass.driver.get());
		try {
			Thread.sleep(Duration.ofSeconds(2));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@When("The user searchs samsung")
	public void searchForSamsung() {
		amazon.searchForSamsung();
		

	}

	@And("adds it to the cart")
	public void addProductToCart() {
		amazon.selectProduct();
	}
	
	@Then("The user should be able to click add to cart")
	public void goToCart() {
		amazon.goToCart();
	}
}
