package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProductPage.Login_Home;
import ProductPage.Login_Page;
import ProductPage.Store;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Store_Signup {

	WebDriver driver;
	
	@BeforeTest
	public void start() {
		WebDriverManager.edgedriver().setup();
		driver=new EdgeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
	}
	@Test(priority = 0)
	public void test() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Store sign=new Store(driver);
		sign.sign_up();
		sign.user_name("saraths@techmindz");
		sign.passwd("12345678");
		sign.button();
		sign.alert();
		sign.closeButton();
	}
	@Test(priority = 1)
	public void test2() {
		Login_Page log=new Login_Page(driver);
		log.log_in();
		log.user_name("sarath@techmindz");
		log.passwd("12345678");
		log.buttn();
		
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Cart']")).isDisplayed(),"Cart is visible");
	}
	@Test(priority = 2)
	public void test3() throws InterruptedException {
		Login_Home home=new Login_Home(driver);
		Thread.sleep(3000);
		home.linkClick();
		home.addToCart();
		home.cartClick();
		home.orderPlace();
		home.namee("srt");
		home.contry("india");
		home.cityy("kottayam");
		home.cardd("1234");
		home.monthh("april");
		home.yearr("2025");
		home.purchasee();
		home.okay();
	}
}
