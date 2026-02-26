package com.example.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.example.utils.HelperClass;

public class RegisterPOM {
	
	 private WebDriver driver;

	    // Locators
	    private By FirstName = By.xpath("//*[@id=\"signatory_first_name\"]");
	    private By LastName = By.xpath("//*[@id=\"signatory_last_name\"]");
        private By Email = By.xpath("//*[@id=\"email\"]");
	    private By Password = By.xpath("//*[@id=\"password\"]");
	    private By CompanyName = By.xpath("//*[@id=\"name\"]");
	    private By Telp = By.xpath("//*[@id=\"formRegister\"]/div[5]/div[2]/div/input");
	    private By Country = By.xpath("//*[@id=\"country\"]");
	    private By Agreement = By.xpath("//*[@id=\"formRegister\"]/div[6]/div/input");
	    private By NextStep = By.xpath("//*[@id=\"btn-register\"]");

	    // Page actions
	    public void navigateToGoogle() {
	        //driver.get("https://www.google.com");
	        HelperClass.getDriver().get("https://www.google.com");
	    }

	    public void inputdata(String fname, String lname, String email, String password, String cname, String telp, String countryname) {
	    	HelperClass.waitForElementToBeVisible(FirstName);
	    	HelperClass.waitForElementToBeClickable(FirstName);
	    	
	    	HelperClass.waitForElementToBeVisible(LastName);
	    	HelperClass.waitForElementToBeClickable(LastName);
	    	
	    	HelperClass.waitForElementToBeVisible(Email);
	    	HelperClass.waitForElementToBeClickable(Email);
	    	
	    	HelperClass.waitForElementToBeVisible(Password);
	    	HelperClass.waitForElementToBeClickable(Password);
	    	
	    	HelperClass.waitForElementToBeVisible(CompanyName);
	    	HelperClass.waitForElementToBeClickable(CompanyName);
	    	
	    	HelperClass.waitForElementToBeVisible(Telp);
	    	HelperClass.waitForElementToBeClickable(Telp);
	    	
	    	HelperClass.waitForElementToBeVisible(Country);
	    	HelperClass.waitForElementToBeClickable(Country);
	    	
	    	HelperClass.waitForElementToBeVisible(Agreement);
	    	HelperClass.waitForElementToBeClickable(Agreement);
	    	
	    	HelperClass.waitForElementToBeVisible(NextStep);
	    	HelperClass.waitForElementToBeClickable(NextStep);
	    	
	    	
	    	
	    	
	    	
	    	HelperClass.getDriver().findElement(FirstName).sendKeys(fname);
	    	HelperClass.getDriver().findElement(LastName).sendKeys(lname);
	    	HelperClass.getDriver().findElement(Email).sendKeys(email);
	    	HelperClass.getDriver().findElement(Password).sendKeys(password);
	    	HelperClass.getDriver().findElement(CompanyName).sendKeys(cname);
	    	HelperClass.getDriver().findElement(Telp).sendKeys(telp);
	    	HelperClass.getDriver().findElement(Country).click();
	    	HelperClass.getDriver().findElement(Country).sendKeys(countryname);
	    	HelperClass.getDriver().findElement(Country).sendKeys(org.openqa.selenium.Keys.ENTER);

	    	 //HelperClass.getDriver().findElement(googleSearchBox).submit();
	    }
	    
	    public void agreement() {
	    	HelperClass.getDriver().findElement(Agreement).click();
	    	HelperClass.getDriver().findElement(NextStep).click();
	    }

	    //public boolean isSearchResultsDisplayed() {
	      //  return HelperClass.getDriver().findElements(searchResults).size() > 0;
	    //}

}
