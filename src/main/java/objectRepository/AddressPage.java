package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressPage {
	WebDriver driver;

	public AddressPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@placeholder='Enter PIN Code']")
	private WebElement pinCodeTF;
	
	@FindBy(xpath = "//button[text()='Check']")
	private WebElement checkBtn;
	
	@FindBy(xpath = "//div[@class='c-PJLV c-bXbWpx c-bXbWpx-ignaFez-css']")
	private WebElement addressBtn;
	
	
	
	@FindBy(xpath = "(//input[@class='c-hyTvNG c-hyTvNG-iYwIKb-css'])[1]")
	private WebElement BillTo;
	
	@FindBy(xpath = "(//input[@class='c-hyTvNG c-hyTvNG-iYwIKb-css'])[2]")
	private WebElement mobilenumber;
	
	@FindBy(xpath = "//input[@class='c-hyTvNG c-hyTvNG-idNIXuI-css']")
	private WebElement pincode;
	
	@FindBy(xpath = "(//input[@class='c-hyTvNG c-hyTvNG-iYwIKb-css'])[3]")
	private WebElement houseNum;
	
	@FindBy(xpath = "(//input[@class='c-hyTvNG c-hyTvNG-iYwIKb-css'])[4]")
	private WebElement streetName;
	
	@FindBy(xpath = "//input[@id='home']")
	private WebElement HomeAddress;
	
	
	@FindBy(xpath = "//button[@class='c-gjdJOs c-gjdJOs-ifwWUON-css']")
	private WebElement save;

	public WebElement getPinCodeTF() {
		return pinCodeTF;
	}


	public WebElement getCheckBtn() {
		return checkBtn;
	}


	public WebElement getAddressBtn() {
		return addressBtn;
	}


	public WebElement getDeliverTo() {
		return BillTo;
	}


	public WebElement getPincode() {
		return pincode;
	}


	public WebElement getHouseNum() {
		return houseNum;
	}


	public WebElement getStreetName() {
		return streetName;
	}


	public WebElement getHomeAddress() {
		return HomeAddress;
	}


	public WebElement getSaveAndContinue() {
		return save;
	}


	public WebElement getMobilenumber() {
		return mobilenumber;
	}

}
