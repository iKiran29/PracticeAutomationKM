package Package1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import BaseClassUtility.PracticeBaseClass;
import Repository.LoginPage;
import Utilities.FileUtility;

public class pract extends PracticeBaseClass{
		
	@Test(invocationCount = 4 , threadPoolSize = 2)
	public void pract1() throws Throwable {
	
	WebDriver driver = new ChromeDriver();
	FileUtility fLib = new FileUtility();
	String URL = fLib.getDataFromPropertiesFile("Url");
	String USERNAME = fLib.getDataFromPropertiesFile("Username");
	String PASSWORD = fLib.getDataFromPropertiesFile("Password");

	driver.manage().window().maximize();
	driver.get(URL);
	
	LoginPage lp = new LoginPage(driver);
	WebElement usname = lp.getUsernameEdt();
//	WebElement usname = driver.findElement(By.id("username"));
	usname.sendKeys(USERNAME);
	Thread.sleep(2000);
	driver.navigate().refresh();
	usname.sendKeys(USERNAME);
	
	driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
	driver.findElement(By.xpath("//button[text()='Sign in']")).click();
	
	driver.quit();
	}
}

