package Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//a[text()='Projects']")
	private WebElement projLink;
	
	@FindBy(xpath = "//div[@title='Logout']/*[name()='svg']")
	private WebElement logoutEdt;

	public WebElement getProjLink() {
		return projLink;
	}

	public WebElement getLogoutEdt() {
		return logoutEdt;
	}
	
//	public void clickOnProject() {
//		projLink.click();
//	}
//	public void LogOut() {
//		logoutEdt.click();
//	}
}
