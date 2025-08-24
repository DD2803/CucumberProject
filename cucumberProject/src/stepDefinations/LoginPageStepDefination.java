package stepDefinations;

import PageClass.Loginpage;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LoginPageStepDefination {
	
	Loginpage lp = new Loginpage();
	
	@Given("^ I am the user of an application$")
	public void i_am_the_user_of_an_application() throws Throwable{
		lp.openURL();
		}
	
	@When("^user enter valid username$")
	public void user_enter_valid_username() throws Throwable{
		lp.enterUsername();
	    }
	
	@When("^user enter valid password$")
	public void user_enter_valid_password() throws Throwable{
		lp.enterPassword();
	    }
	
	@When("^user click on login button$")
	public void user_click_login_button() throws Throwable{
		lp.clickLoginButton();
	    }
	@Then("^user should be able to login successfully$")
	public void user_should_be_able_to_logn_successfully() throws Throwable{
		lp.verifyLogin();
	    }
}
