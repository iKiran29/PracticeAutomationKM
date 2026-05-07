package Package1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import BaseClassUtility.PracticeBaseClass;
import Repository.HomePage;

public class practice1 extends PracticeBaseClass {
	
	@Test
	public void login() throws Throwable {
	
		String projName = eLib.getDataFromExcel("proj", 1, 2);
		String projManger = eLib.getDataFromExcel("proj", 1, 3);
		
		Thread.sleep(2000);
		Thread.sleep(2000);
		
		HomePage hp = new HomePage(driver);
		hp.getProjLink().click();
			
		//driver.findElement(By.xpath("//a[text()='Projects']")).click();
		driver.findElement(By.xpath("//span[text()='Create Project']")).click();
		
		
		driver.findElement(By.name("projectName")).sendKeys(projName);
		driver.findElement(By.name("createdBy")).sendKeys(projManger);
		
		WebElement dropdown = driver.findElement(By.xpath("//select[@name='status' and not(@class)]"));
		Select sel = new Select(dropdown);
		sel.selectByVisibleText("Created");
		
		driver.findElement(By.xpath("//input[@value='Add Project']")).click();
	
		
		String Db_url = fLib.getDataFromPropertiesFile("Db_url");
		String Db_usn = fLib.getDataFromPropertiesFile("Db_username");
		String Db_pwd = fLib.getDataFromPropertiesFile("Db_password");
		
		Connection con = DriverManager.getConnection(Db_url, Db_usn, Db_pwd);
		Statement stat = con.createStatement();
		ResultSet result = stat.executeQuery("Select * from project;");
		
		while(result.next()) {
		
			if(result.getString(4).equals(projName)) {
				System.out.println(projName + " Project Successfully created");
				break;
			}
		}
	}
}
	


