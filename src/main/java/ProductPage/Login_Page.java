package ProductPage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_Page {

	WebDriver driver;
	
	@FindBy(xpath = "//a[text()='Log in']")WebElement click;
	@FindBy(xpath = "//input[@id='loginusername']")WebElement username;
	@FindBy(xpath = "//input[@id='loginpassword']")WebElement password;
	@FindBy(xpath = "//button[text()='Log in']")WebElement button;
	
	public Login_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void log_in() {
		click.click();
	}
	public void user_name(String uname) {
		username.sendKeys(uname);
	}
	public void passwd(String pwd) {
	password.sendKeys(pwd);
	} 
	public void buttn() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(button));
		button.click();
	}
	
	
}
