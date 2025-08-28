package objectRepository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;

	WebDriverWait wait;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}


	@FindBy(xpath = "//span[normalize-space()='Medicine']")
	private WebElement medicine;
	
	@FindBy(xpath = "//a[@class='c-iWbDBM c-iWbDBM-ijWwrnY-css'][normalize-space()='Healthcare']")
	private WebElement healthCare;
	
	@FindBy(xpath = "//a[@class='c-iWbDBM c-iWbDBM-ijWwrnY-css'][normalize-space()='Doctor Consult']")
	private WebElement doctorConsult;
	
	@FindBy(xpath = "//a[@class='c-iWbDBM c-iWbDBM-ijWwrnY-css'][normalize-space()='Lab Tests']")
	private WebElement labTest;
	
	@FindBy(xpath = "(//span[text()='Select Pincode'])[1]")
	private WebElement pincode;
	
	@FindBy(linkText = "Hello, Log in")
	private WebElement login;
	
	@FindBy(xpath = "//span[text()='Offers' and @xpath='1']")
	private WebElement offer;
	
	@FindBy(xpath = "//span[text()='Cart']")
	private WebElement cart;
	
	@FindBy(xpath = "(//span[text()='User'])[1]")
	private WebElement user;
	
	
	
	public WebElement getUser() {
		return user;
	}


	public WebElement getMedicine() {
		return medicine;
	}

	public WebElement getHealthCare() {
		return healthCare;
	}

	public WebElement getDoctorConsult() {
		return doctorConsult;
	}

	public WebElement getLabTest() {
		return labTest;
	}

	public WebElement getPincode() {
		return pincode;
	}

	public WebElement getLogin() {
		return login;
	}

	public WebElement getOffer() {
		return offer;
	}

	public WebElement getCart() {
		return cart;
	}
	
	@FindBy(xpath = "(//a[text()='Healthcare'])[2]")
	private WebElement HealthCare2;

	public WebElement getHealthCare2() {
		return HealthCare2;
	}


}
