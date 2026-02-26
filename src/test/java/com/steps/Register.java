package com.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


import com.example.pom.RegisterPOM;

import com.example.utils.HelperClass;

import org.testng.Assert;

public class Register {
	
	 RegisterPOM objRegister = new RegisterPOM();
	
	@Given("User is on Mobipaid register page {string}")
	public void user_is_on_mobipaid_register_page(String url) {
		 HelperClass.openPage(url);
	}

	@When("the user enters firstname {string} and lastname {string} and email {string} and password {string} and company name {string} and phone number {string} and country {string}")
	public void the_user_enters_firstname_and_lastname_and_email_and_password_and_company_name_and_phone_number_and_country(String string, String string2, String string3, String string4, String string5, String string6, String string7) {
	    // Write code here that turns the phrase above into concrete actions
	    //objRegister.inputdata(string, string2, string3, string4, string5, string6, string7);
	    objRegister.inputdata(string, string2, string3, string4, string5, string6, string7);
	}

	@When("user clicks on agreement checkbox on register page and next step button on Mobipaid register page")
	public void user_clicks_on_agreement_checkbox_on_register_page_and_next_step_button_on_mobipaid_register_page() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		objRegister.agreement();
		try {
		    Thread.sleep(5000); // Pauses for 5000 milliseconds (5 seconds)
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}
	}

	@Then("the user should be on the nextstep")
	public void the_user_should_be_on_the_nextstep() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

}
