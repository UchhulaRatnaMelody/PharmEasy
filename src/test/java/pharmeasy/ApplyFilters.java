//package pharmeasy;
//
//import org.openqa.selenium.WebElement;
//import org.testng.annotations.Test;
//
//import baseClassUtility.BaseClass;
//import genericUtility.WebDriverUtility;
//import objectRepository.HealthCare;
//import objectRepository.HomePage;
//
//public class ApplyFilters extends BaseClass {
//	HomePage hp;
//	HealthCare hc;
//	WebDriverUtility wdu;
//	
//	@Test
//	public void ApplyFil() {
//		hp = new HomePage(driver);
//		hc = new HealthCare(driver);
//		
//		WebElement health = hp.getHealthCare();
//		wdu.moveToEle(health, driver);
//		
//		WebElement food = hc.getFoodAndDrinks();
//		wdu.moveToEle(food, driver);
//		
//		hc.getHoney().click();
//		
//	}
//
//}


package pharmeasy;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import objectRepository.HealthCare;
import objectRepository.HomePage;

public class ApplyFilters extends BaseClass {
    HomePage hp;
    HealthCare hc;

    @Test
    public void ApplyFil() {
        hp = new HomePage(driver);
        hc = new HealthCare(driver);

        WebElement health = hp.getHealthCare();
        wdu.moveToEle(health, driver);

        WebElement food = hc.getFoodAndDrinks();
        wdu.moveToEle(food, driver);

        hc.getHoney().click();
    }
}
