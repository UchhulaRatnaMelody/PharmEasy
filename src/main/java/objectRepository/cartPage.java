package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartPage {
	WebDriver driver;

	public cartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Coupon
	
	
	@FindBy(xpath = "//div[text()='Apply coupon']")
	private WebElement coupon;
	
	@FindBy(xpath = "//input[@class='Input_input__3uHRX OfferDrawer_input__I2hEE']")
	private WebElement enterCoupon;
	
	public WebElement getCoupon() {
		return coupon;
	}

	public WebElement getEnterCoupon() {
		return enterCoupon;
	}
	
	@FindBy(xpath = "(//div[text()='APPLY'])[1]")
	private WebElement validCoupon;
	
	
	
	@FindBy(xpath = "//span[text()='APPLY']")
	private WebElement Apply;

	public WebElement getApply() {
		return Apply;
	}

	public WebElement getValidCoupon() {
		return validCoupon;
	}

}
