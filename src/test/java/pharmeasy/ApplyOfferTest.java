package pharmeasy;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import genericUtility.PropertyFileUtility;
import objectRepository.HealthCare;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductPageDetails;
import objectRepository.cartPage;

public class ApplyOfferTest extends BaseClass{
    HomePage hp;
    HealthCare hc;
    ProductPageDetails ppd;
    cartPage cp;
    LoginPage lp;
    PropertyFileUtility pfu;
    

    @Test
    public void ApplyFil() throws InterruptedException, IOException {
        hp = new HomePage(driver);
        hc = new HealthCare(driver);
        lp = new LoginPage(driver);
        pfu = new PropertyFileUtility();
        String phone = pfu.readDataFromProperty("phone");
        String coupon = pfu.readDataFromProperty("coupon");

        WebElement health = hp.getHealthCare();
        wdu.moveToEle(health, driver);

        WebElement food = hc.getFoodAndDrinks();
        wdu.moveToEle(food, driver);

        hc.getHoney().click();
        
        ppd = new ProductPageDetails(driver);
        WebElement Name = ppd.getProductName();
        wdu.explicitWait(driver, Name, 20);
        Name.click();
       
        WebElement btn = ppd.getCartButton();
        wdu.explicitWait(driver, btn, 20);
        btn.click();
        
        ppd.getQuantity().click();
        
        WebElement cart = hp.getCart();
        wdu.EleToDisplay(cart, driver);
        cart.click();
		JavascriptExecutor jse=(JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0,200)");
		
		cp = new cartPage(driver);
		
		
		
 
		Thread.sleep(2000);
		cp.getCoupon().click();
		WebElement couponTF = cp.getEnterCoupon();
		couponTF.sendKeys(coupon);
		cp.getApply().click(); 
		Thread.sleep(3000);
		lp.getMobileToApplyCoupon().click();
		lp.getMobileToApplyCoupon().sendKeys("9390899287");
		lp.getSubmitApply().click();
		Thread.sleep(30000);
		lp.getContine().click();
		cp.getApply().click(); 
    }
}



//cp.getValidCoupon().click();
//Thread.sleep(3000);
//cp.getApply().click();