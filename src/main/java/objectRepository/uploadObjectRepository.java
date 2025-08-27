package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class uploadObjectRepository {
	
	WebDriver driver;

	public uploadObjectRepository(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//div[@id='upload'])[1]")
	private WebElement upload;
	
	@FindBy(xpath = "//div[@class='styles_titleWrapper__u4ggI")
	private WebElement prescription;

	public WebElement getUpload() {
		return upload;
	}

	public WebElement getPrescription() {
		return prescription;
	}

}
