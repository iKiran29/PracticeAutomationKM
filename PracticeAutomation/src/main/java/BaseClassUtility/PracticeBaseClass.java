package BaseClassUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import Repository.HomePage;
import Repository.LoginPage;
import Utilities.DataBaseUtility;
import Utilities.ExcelUtility;
import Utilities.FileUtility;

public class PracticeBaseClass {
	
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public DataBaseUtility dLib = new DataBaseUtility();
	public WebDriver driver = null;
	public static WebDriver ldriver = null;
	
	@BeforeSuite(alwaysRun=true)
	public void configureBs() {
		dLib.connectDb();	
	}
	
	@Parameters("browser")
	@BeforeClass(alwaysRun=true)
	public void configureBc(String BROWSER) throws Throwable {
		//String BROWSER = fLib.getDataFromPropertiesFile("Browser");
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}else if(BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}else if(BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}else {
			driver = new ChromeDriver();
		}
		ldriver=driver;
	}
	@BeforeMethod(alwaysRun=true)
	public void configureBm() throws Throwable {
		String URL = fLib.getDataFromPropertiesFile("Url");
		String USERNAME = fLib.getDataFromPropertiesFile("Username");
		String PASSWORD = fLib.getDataFromPropertiesFile("Password");
		LoginPage lp = new LoginPage(driver);
		lp.LoginToApp(URL, USERNAME, PASSWORD);		
	}
	@AfterMethod(alwaysRun=true)
	public void configureAm() {
		HomePage hp = new HomePage(driver);
		hp.getLogoutEdt();
	}
	@AfterClass(alwaysRun=true)
	public void configureAc() {
		driver.quit();
	}
	@AfterSuite(alwaysRun=true)
	public void configureAs() throws Throwable {
		dLib.closeDb();
	}

}
