package pharmeasy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import baseClassUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.Medicine;
import objectRepository.ProductPageDetails;

public class AddToCart extends BaseClass {
	HomePage hp;
	WebDriverUtility wdu;
	Medicine med;
	ProductPageDetails ppd;

	@Test
	public void setup() throws EncryptedDocumentException, IOException, InterruptedException{
		
		//object creation from generic utility
		hp = new HomePage(driver);
		med = new Medicine(driver); 
		ppd = new ProductPageDetails(driver);
		wdu = new WebDriverUtility();
		
		ExcelFileUtility eu;
		
		//click on medicine
		WebElement medicine = hp.getMedicine();
		medicine.click();
		
		//searching medicine
		eu = new ExcelFileUtility();
		String name = eu.readDataFromExcel("MediName", 1, 0);
		med.searchMedicine(name);

        //reading data from excel to add medicines to cart
		int rowCount = eu.getRowCount("addToCart"); 
		for (int i = 1; i <= rowCount; i++) {  
		    String MediName = eu.readDataFromExcel("addToCart", i, 0);
		    String MediQuan = eu.readDataFromExcel("addToCart", i, 1);
		    ppd.getAddToCartButton(MediName, MediQuan); 
		    Thread.sleep(5000);
		}
		
		//click on cart to view the cart
		hp.getCart().click();
		JavascriptExecutor jse=(JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0,300)");
		
		
		
		//Reading Medicine Name from Excel to perform validation
		ArrayList<String> ExpectLabel = new ArrayList();
        for (int i = 1; i <= rowCount; i++) {  
		    String MediName = eu.readDataFromExcel("addToCart", i, 0);
		    ExpectLabel.add(MediName);
         }
       
        //Reading Medicine quantity from excel to perform validation
       ArrayList<String> ExpectedQuantity = new ArrayList();
       for (int i = 1; i <= rowCount; i++) {
           String MediQuan = eu.readDataFromExcel("addToCart", i, 1);
           ExpectedQuantity.add(MediQuan);
       }
       
       
       //soft assert since there are 2 validations
       SoftAssert sa = new SoftAssert();
        
       
       //fetching the medicine name from cart 
		List<WebElement> ActualLabel = driver.findElements(By.xpath("//div[@class='ProductCard_heading__XO_wB']"));

		for (int j = 0; j < ActualLabel.size(); j++) {
			sa.assertEquals(ActualLabel.get(j).getText(), ExpectLabel.get(j), "Not equal");
			Reporter.log(ActualLabel.get(j).getText(), true);
		}

		
		//fetching medicine quantity from cart
		List<WebElement> ActualQuantity = driver.findElements(By.xpath("//div[@aria-haspopup='listbox']"));
		for (int k = 0; k < ActualQuantity.size(); k++) {
			sa.assertEquals(ActualQuantity.get(k).getText().replace("Qty","").trim(), ExpectedQuantity.get(k),"Not equal");
			Reporter.log(ActualQuantity.get(k).getText(), true);
		}
		
		sa.assertAll();
		
    }

}
