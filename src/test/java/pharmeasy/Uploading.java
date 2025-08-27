package pharmeasy;

import java.io.IOException;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.AddressPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.uploadObjectRepository;

public class Uploading  extends BaseClass{
	
	HomePage hp ;
	PropertyFileUtility pfu;
	LoginPage lp;
	AddressPage Ap;
	WebDriverUtility wdu;
	uploadObjectRepository UOR;
	
	//WebDriver driver;
	@BeforeMethod
	  public void beforeMethod() throws IOException, InterruptedException {
		hp = new HomePage(driver);
		pfu = new PropertyFileUtility();
		lp = new LoginPage(driver);
	
//		String phoneNo = pfu.readDataFromProperty("phone");
		hp.getLogin().click();
		lp.getMobile().sendKeys("9390899287");
		lp.getSendOPTBtn().click();
		Thread.sleep(40000);
		lp.getSendOPTBtn().click();
		
	  }
	@Test
	public void upload() throws InterruptedException, FindFailed {
		UOR = new uploadObjectRepository(driver);
		try {
//		driver.findElement(By.xpath("(//div[@id='upload'])[1]")).click();
			UOR.getUpload().click();
			
		}catch (Exception e) {
//			driver.findElement(By.xpath("(//div[@id='upload'])[1]")).click();
			UOR.getUpload().click();	
		}
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[@class='styles_titleWrapper__u4ggI']")).click();
		
		Screen sc=new Screen();
		Pattern dowload = new Pattern("C:\\Users\\ratna\\OneDrive\\Pictures\\Screenshots 1\\download.png");
		sc.wait(dowload,10);
		sc.click(dowload);
		
//		Pattern open1= new Pattern("C:\\Users\\ratna\\OneDrive\\Pictures\\Screenshots 1\\open.png");

		
		Pattern photo= new Pattern("C:\\Users\\ratna\\OneDrive\\Pictures\\Screenshots 1\\Prescriptiondocu.png");
		sc.wait(photo,5);
		sc.click(photo);
		
		
		Pattern open2= new Pattern("C:\\Users\\ratna\\OneDrive\\Pictures\\Screenshots 1\\open.png");
		sc.wait(open2,5);
		sc.click(open2);
	}

}
