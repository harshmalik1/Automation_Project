package org.TestRunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions
(
features = "src/test/resources/Features/LoginPage.feature",
glue = "org.StepDefination",
monochrome = true,
dryRun = false,
tags = "",

plugin = 
{
		
"html:target/html_report/cucumber_reports.html",
"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",


}


)
public class Runner extends AbstractTestNGCucumberTests 
{
	@DataProvider (parallel = true)
	public Object[][] scenarios()
	{
		return super.scenarios();
	}
}
