package ProductPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_Home {

	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//a[text()='Samsung galaxy s6']//self::a")WebElement link;
	@FindBy(xpath = "//a[text()='Add to cart']")WebElement addCart;
	@FindBy(xpath = "//a[text()='Cart']")WebElement cart;
	@FindBy(xpath = "//button[text()='Place Order']")WebElement placeOrder;
	@FindBy(xpath = "//input[@id='name']")WebElement name;
	@FindBy(xpath = "//input[@id='country']")WebElement country;
	@FindBy(xpath = "//input[@id='city']")WebElement city;
	@FindBy(xpath = "//input[@id='card']")WebElement card;
	@FindBy(xpath = "//input[@id='month']")WebElement month;
	@FindBy(xpath = "//input[@id='year']")WebElement year;
	@FindBy(xpath = "//button[text()='Purchase']")WebElement purchase;
	@FindBy(xpath = "//button[text()='OK']")WebElement ok;
	
	public Login_Home(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(20));

		PageFactory.initElements(driver, this);
	}
	public void linkClick() {
		driver.navigate().refresh();
		wait.until(ExpectedConditions .visibilityOfElementLocated(By.xpath("//a[text()='Samsung galaxy s6']//self::a")));
		wait.until(ExpectedConditions.elementToBeClickable(link)).click();
		
		
	}
	public void addToCart() {
		
		wait.until(ExpectedConditions.elementToBeClickable(addCart)).click();
		
	}
	public void cartClick() {
		wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
		
	}
	public void orderPlace() {
		wait.until(ExpectedConditions.elementToBeClickable(placeOrder)).click();
		
	}
	public void namee(String Uname) {
		wait.until(ExpectedConditions.visibilityOf(name)).sendKeys(Uname);
		
	}
	public void contry(String cntry) {
		wait.until(ExpectedConditions.visibilityOf(country)).sendKeys(cntry);
		
	}
	public void cityy(String cty) {
		wait.until(ExpectedConditions.visibilityOf(city)).sendKeys(cty);
		
	}
	public void cardd(String crd) {
		wait.until(ExpectedConditions.visibilityOf(card)).sendKeys(crd);
		
	}
	public void monthh(String mnth) {
		wait.until(ExpectedConditions.visibilityOf(month)).sendKeys(mnth);
		
	}
	public void yearr(String yr) {
		wait.until(ExpectedConditions.visibilityOf(year)).sendKeys(yr);
		
	}
	public void purchasee() {
		wait.until(ExpectedConditions.elementToBeClickable(purchase)).click();
		
	}
	public void okay() {
		wait.until(ExpectedConditions.elementToBeClickable(ok)).click();
	}
}
