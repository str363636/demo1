package stepDefinitions;

import io.cucumber.java.en.*;

import static org.junit.Assert.assertTrue;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import pageObjects.LoginPage;
import pageObjects.PageObjectManager;
import utilities.BaseTest;

public class LoginSteps {

    WebDriver driver = BaseTest.getDriver();
    PageObjectManager manager = new PageObjectManager(driver);
    LoginPage loginPage;
    
    

    @Given("User is on login page")
    public void user_on_login_page() {
        driver.get("https://app.rewinhealth.com/#/login");
    }

    @When("User enters username {string} and password {string}")
    public void enter_credentials(String username, String password) throws InterruptedException {
        loginPage = manager.getLoginPage();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
 //       Thread.sleep(5000);
        loginPage.clickLogin();
    }



    @Then("Home page should be displayed {string}")
    public void home_page_should_be_displayed(String string) throws InterruptedException {
    	
    	String xpath = String.format("//*[contains(text(), \"%s\")]", string);
    	System.out.println("xpath is"+xpath);
   	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
        String k = driver.findElement(By.xpath(xpath)).getText();
        System.out.println("xpath value"+k);
        boolean equals = k.equals(string);
        System.out.println("boolean value"+equals);
        
        driver.quit();


    }
    }




