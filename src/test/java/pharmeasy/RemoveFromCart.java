package pharmeasy;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.Medicine;
import objectRepository.ProductPageDetails;

public class RemoveFromCart extends BaseClass {
	
	HomePage hp;
	WebDriverUtility wdu;
	Medicine med;
	ProductPageDetails ppd;
	ExcelFileUtility eu;
	

	@Test
	public void setup() throws EncryptedDocumentException, IOException, InterruptedException{
		
		//object creation from generic utility
		hp = new HomePage(driver);
		med = new Medicine(driver); 
		ppd = new ProductPageDetails(driver);
		wdu = new WebDriverUtility();
		
		
		//click on medicine
		WebElement medicine = hp.getMedicine();
		medicine.click();
		
		//searching medicine by clicking on medicine
		eu = new ExcelFileUtility();
		med.searchMedicine("12");
	

	}
	@Test(dependsOnMethods = "setup",dataProvider = "medicineData")
	public void search(String medicineName) throws InterruptedException {
		WebElement searchBar = ppd.getSearchBarInProd();
		searchBar.click();
		searchBar.clear();
	    searchBar.sendKeys(medicineName);
		ppd.getSearchicon().click();
		WebElement item = ppd.getAddToCart();
		wdu.scrollToEle(item, driver);
		item.click();
		WebElement qty = ppd.getQuantity();
		wdu.moveToEle(qty, driver);
		qty.click();
		Thread.sleep(5000);	
		
	}
	
	@Test(dependsOnMethods = "search")
	public void remove() throws InterruptedException {
		JavascriptExecutor jse=(JavascriptExecutor) driver;
//		WebElement rem;
		ppd = new ProductPageDetails(driver);
		wdu = new WebDriverUtility();
		
		ppd.getViewcart().click();
		Thread.sleep(2000);
		
		ppd.getRemQty().click();
	 	WebElement getRemoveQntyNum = ppd.getRemoveQntyNum();
	 	wdu.explicitWait(driver, getRemoveQntyNum, 20);
	 	wdu.moveToEle(getRemoveQntyNum, driver);
	 	getRemoveQntyNum.click();
	 	
	 	WebElement getRemoveIcon = ppd.getRemoveIcon();
	 	Thread.sleep(5000);
	 	getRemoveIcon.click();
		WebElement rem = ppd.getRemove();
		jse.executeScript("arguments[0].scrollIntoView(true)",rem);
		Thread.sleep(5000);
		jse.executeScript("arguments[0].click();", rem);
		
		//verification
		String expected ="0 Items in your Cart";
		String actual = ppd.getMessage().getText();
		Assert.assertEquals(actual, expected,"not removed");
		Reporter.log("Removed successfully " +actual,true);
	}
	
//data provider
	@DataProvider(name = "medicineData")
	public Object[][] getMedicineData() throws IOException {
	    ExcelFileUtility eu = new ExcelFileUtility();
	    return eu.readAllData("MediName");
	}
	

}
