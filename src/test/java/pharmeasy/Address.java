package pharmeasy;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.AddressPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class Address extends BaseClass {
	
	HomePage hp ;
	PropertyFileUtility pfu;
	LoginPage lp;
	AddressPage Ap;
	WebDriverUtility wdu;
	
	@BeforeMethod
	  public void beforeMethod() throws IOException, InterruptedException {
		hp = new HomePage(driver);
		pfu = new PropertyFileUtility();
		lp = new LoginPage(driver);
		
		
		
		String phoneNo = pfu.readDataFromProperty("phone");
		hp.getLogin().click();
		lp.getMobile().sendKeys("9390899287");
		lp.getSendOPTBtn().click();
		Thread.sleep(30000);
		lp.getSendOPTBtn().click();
		
	  }
	
  @Test
  public void newAddress() throws InterruptedException {
	  hp = new HomePage(driver);
	  Ap = new AddressPage(driver);
	  wdu = new WebDriverUtility();
	  try {
	  WebElement pin = hp.getPincode();
	  }catch(Exception e){
		  WebElement pin = hp.getPincode();
	  }
	  WebElement pin = hp.getPincode();
	  Thread.sleep(5000);
	  wdu.EleToDisplay(pin, driver);
	  pin.click();
	  wdu.EleToDisplay(pin, driver);
	  Ap.getAddressBtn().click();
	  Ap.getDeliverTo().sendKeys("Melody");
	  Ap.getMobilenumber().sendKeys("9019748968");
	  Ap.getPincode().sendKeys("560077");
	  Ap.getHouseNum().sendKeys("39 anugraha fram");
	  Ap.getStreetName().sendKeys("anagalapura");
	  Ap.getHomeAddress().click();
	  Ap.getSaveAndContinue().click();
	  
	  
  }
  

}
