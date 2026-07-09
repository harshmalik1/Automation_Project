package org.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions
(
features = "@./target/failedScenarios.text",
glue = "org.StepDefination",
monochrome = true,
dryRun = false,
tags = "",

plugin = 
{
		
"html:target/html_report/cucumber_reports.html",
"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
"rerun:target/failedScenarios.text"

}


)
public class FailedRunner extends AbstractTestNGCucumberTests 
{
}
