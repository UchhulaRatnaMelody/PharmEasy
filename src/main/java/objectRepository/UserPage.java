package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserPage {
	WebDriver driver;

	public UserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@aria-label='login']")
	private WebElement userafterLogin;
	
	@FindBy(xpath = "//a[@href='/account/profile/addresses']")
	private WebElement myAddress;

	public WebElement getUserafterLogin() {
		return userafterLogin;
	}

	public WebElement getMyAddress() {
		return myAddress;
	}

}
