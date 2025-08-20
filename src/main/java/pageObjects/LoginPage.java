package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "email")
	private WebElement txtUsername;

	@FindBy(id = "password")
	private WebElement txtPassword;

	@FindBy(css = "button.signinbtnLogin")
	private WebElement btnLogin;

	public void enterUsername(String uname) {
		txtUsername.sendKeys(uname);
	}

	public void enterPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}

	public void clickLogin() {
		try {

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", btnLogin);
			System.out.println("JavaScript click successful");
		} catch (Exception e) {
			System.out.println("JavaScript click failed, trying Selenium click. Error: " + e.getMessage());
			try {
				// Try Selenium click
				btnLogin.click();
				System.out.println("Selenium click successful");

			} catch (Exception slEx) {
				System.out.println("Both clicks failed! Error: " + slEx.getMessage());
				throw slEx; // rethrow so test knows it failed
			}
		}
	}
}
//    public void clickLogin() {
//    	JavascriptExecutor js = (JavascriptExecutor) driver;
//    	js.executeScript("arguments[0].click();", btnLogin);
//        btnLogin.click();
//    }
//}
