package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(xpath = "//input[@placeholder='Enter your phone number']")
	private WebElement mobile;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement sendOPTBtn;

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getSendOPTBtn() {
		return sendOPTBtn;
	}
	
	@FindBy(xpath = "//input[@id='mobile']")
	private WebElement mobileToApplyCoupon;
	
	@FindBy(xpath = "(//button[@type='submit'])[2]")
	private WebElement submitApply;
	
	@FindBy(xpath = "(//button[text()='Continue'])")
	private WebElement contine;

	public WebElement getMobileToApplyCoupon() {
		return mobileToApplyCoupon;
	}

	public WebElement getSubmitApply() {
		return submitApply;
	}

	public WebElement getContine() {
		return contine;
	}
}
