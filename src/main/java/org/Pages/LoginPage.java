package org.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{

		WebDriver driver;
		
		//1st step - Identify all WebElement and Declare them Globally  |DECLERATION
		
		@FindBy(id = "user-name") private WebElement usernameField;
		@FindBy(id = "password") private WebElement passwordField;
		@FindBy(id = "login-button") private WebElement loginButton;
		@FindBy(className = "app_logo") private WebElement logo;
		@FindBy(id = "react-burger-menu-btn") private WebElement hamburger;
		@FindBy(id = "logout_sidebar_link") private WebElement logoutLink;
		
		//2nd step  - Create Constructor & Initialize Global WebElement | INITIALIZATION
		
		public LoginPage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
			this.driver = driver;
		}
		
		//3rd Step - Create public getter methods for all WebElement | UTILIZATION
		
		public void loginToApplication(String username, String password) {
			usernameField.sendKeys(username);
			passwordField.sendKeys(password);
			loginButton.click();
		}
		
		public boolean isLoginSuccessful() {
			return logo.isDisplayed();
		}
		public String getTitle() {
			return driver.getTitle();
		}
		
		public String getCurrentUrl() 
		{
			return driver.getCurrentUrl();
			
		}
		
		
		
		public void logout() {
			hamburger.click();
			logoutLink.click();
		}
		
		

	}


