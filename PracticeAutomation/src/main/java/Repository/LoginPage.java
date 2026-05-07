package Repository;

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
	@FindBy(name = "username")
	private WebElement usernameEdt;
	
	@FindBy(name = "password")
	private WebElement passwordEdt;
	
	@FindBy(xpath = "//button[text()='Sign in']")
	private WebElement signinedt;
	


	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getSigninedt() {
		return signinedt;
	}
	
	public void LoginToApp(String Url,String Username, String Password) {
		driver.get(Url);
		driver.manage().window().maximize();	
		usernameEdt.sendKeys(Username);
		passwordEdt.sendKeys(Password);
		signinedt.click();
	}
	

}
