package ProductPage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Store {

	WebDriver driver;
	
	@FindBy(xpath = "//a[text()='Sign up']")WebElement signup;
	@FindBy(xpath = "//input[@id='sign-username']")WebElement username;
	@FindBy(xpath = "//input[@id='sign-password']") WebElement password;
	@FindBy(xpath = "//button[text()='Sign up']") WebElement signupButton;
	@FindBy(xpath = "//button[text()='Sign up']//preceding::button[1]")WebElement close;
	
	public Store(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	public void sign_up() {
		signup.click();
	}
	public void user_name(String uname) {
		username.sendKeys(uname);
	}
	public void passwd(String pwd) {
		password.sendKeys(pwd);
	}
	public void button() {
		signupButton.click();
		
	}
	public void alert() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
	}
	public void closeButton() {
		close.click();
	}
}
