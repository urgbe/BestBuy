package com.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
    features = "src\\test\\resource\\Features\\BestBuy.feature",
    glue = "com.stepsDef",
   // plugin = {"usage"},// helps me for reporting purpose
    //plugin={"pretty","html:target/CucumberReport/Cucumber.html"}//json:target/cucumber.json or junit:target/cucumberJunit.junit
    //plugin= {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:","html:target/CucumberReport/Cucumber.html"}
//    dryRun=true,
//    monochrome=true,
    tags="@TC3",
    		plugin = {
   		        "pretty",
   		        "html:target/CucumberReport/Cucumber.html",
  		        "json:target/CucumberJson.json",
 		        "junit:target/CucumberJunit.xml",
   		        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
    )
     
   
     
  
public class TestRunnerTestNG extends AbstractTestNGCucumberTests{

}
