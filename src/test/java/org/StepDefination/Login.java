package org.StepDefination;

import java.time.Duration;

import org.Pages.LoginPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login 
{
	WebDriver driver;
	LoginPage login;
	@Before
	public void setup()
	{
		driver = new ChromeDriver();
		login = new LoginPage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	
	
	@Given("user is on login page")
	public void user_is_on_login_page() 
	{
		driver.get("https://www.saucedemo.com/");
	}

	@When("user enters {string} and {string}")
	public void user_enters_and(String username, String password) 
	{
		login.loginToApplication(username, password);

	}


	@Then("user navigated to Dashboard page")
	public void user_navigated_to_dashboard_page() 
	{
		login.isLoginSuccessful();
	}

	@Then("title is displayed as {string}")
	public void title_is_displayed_as(String expectedTitle) 
	{
		Assert.assertEquals(driver.getTitle(), expectedTitle);
	}

	@Then("url is displayed as {string}")
	public void url_is_displayed_as(String expectedUrl) 
	{
		Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);

	}
	

	
	@After
	public void tearDown(Scenario scn)
	{
		byte [] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		scn.attach(screenshot,"image/png", scn.getName());
		
		driver.quit();
	}
	

}
