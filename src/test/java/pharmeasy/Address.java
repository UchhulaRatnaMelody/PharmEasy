package pharmeasy;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import baseClassUtility.BaseClassLogin;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.AddressPage;
import objectRepository.EditPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.UserPage;

public class Address extends BaseClassLogin {
	
	HomePage hp ;
	PropertyFileUtility pfu;
	LoginPage lp;
	AddressPage Ap;
	WebDriverUtility wdu;
	UserPage up;
	EditPage ep;
	
	
	
  @Test
  public void newAddress() throws InterruptedException, IOException {
	  hp = new HomePage(driver);
	  Ap = new AddressPage(driver);
	  wdu = new WebDriverUtility();
	  pfu = new PropertyFileUtility();
	  
	  String Name = pfu.readDataFromProperty("Name");
	  String pincode = pfu.readDataFromProperty("pincode");
	  String No = pfu.readDataFromProperty("No");
	  String phoneNo = pfu.readDataFromProperty("phone");
	  String Street = pfu.readDataFromProperty("Street");
	  String editAddress = pfu.readDataFromProperty("editAddress");
	  
	  WebElement pin;
	  try {
	   pin = hp.getPincode();
	  }catch(Exception e){
		  pin = hp.getPincode();
	  }
	  pin = hp.getPincode();
	  Thread.sleep(5000);
	  wdu.EleToDisplay(pin, driver);
	  pin.click();
	  
	  wdu.EleToDisplay(pin, driver);
	  Ap.getAddressBtn().click();
	  
	  Ap.getDeliverTo().sendKeys(Name);
	  Ap.getMobilenumber().sendKeys(phoneNo);
	  Ap.getPincode().sendKeys(pincode);
	  Ap.getHouseNum().sendKeys(No);
	  Ap.getStreetName().sendKeys(Street);
	  Ap.getHomeAddress().click();
	  
	  Ap.getSaveAndContinue().click();
	  
	  //nav to address
	  up = new UserPage(driver);
	  WebElement User = up.getUserafterLogin();
	  try {
		    wdu.moveToEle(User, driver);
		    User.click();
		    wdu.explicitWait(driver, up.getMyAddress(), 10);
		    wdu.scrollIntoView(driver, up.getMyAddress());
		    up.getMyAddress().click();
		} catch (Exception e) {
		    wdu.moveToEle(User, driver);
		    User.click();
		    wdu.explicitWait(driver, up.getMyAddress(), 10);
		    wdu.scrollIntoView(driver, up.getMyAddress());
		    up.getMyAddress().click();
		}

	  up.getMyAddress().click();
	  
	  //edit page operations
	  ep = new EditPage(driver);
	  ep.getEditBtn().click();
	  WebElement editAdd = ep.getEditAddress();
	  editAdd.clear();
	  editAdd.sendKeys(editAddress);
	  ep.getUpdate().click();
	  
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.jss48")));

	  
	  //deleting

  
	  wait.until(ExpectedConditions.elementToBeClickable(ep.getRemoveAddress())).click();
      wait.until(ExpectedConditions.elementToBeClickable(ep.getCancelAddress())).click();
      wait.until(ExpectedConditions.elementToBeClickable(ep.getRemoveAddress())).click();
      wait.until(ExpectedConditions.elementToBeClickable(ep.getDeleteAddress())).click();
      driver.navigate().refresh();
 
	  
  }
  

}
