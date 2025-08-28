package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EditPage {
	WebDriver driver;

	public EditPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Edit']")
	private WebElement editBtn;
	
	@FindBy(xpath = "(//input[@name='name'])")
	private WebElement EditNameTF;
	
	@FindBy(xpath = "(//input[@name='ship-address'])")
	private WebElement editAddress;

	@FindBy(xpath = "//button[text()='UPDATE']")
	private WebElement update;
	
	public WebElement getUpdate() {
		return update;
	}

	public WebElement getEditBtn() {
		return editBtn;
	}

	public WebElement getEditNameTF() {
		return EditNameTF;
	}

	public WebElement getEditAddress() {
		return editAddress;
	}
	
	@FindBy(xpath = "//span[text()='Remove']")
	private WebElement removeAddress;
	
	@FindBy(xpath = "//button[text()='Cancel']")
	private WebElement cancelAddress;
	
	@FindBy(xpath = "//button[text()='Delete']")
	private WebElement DeleteAddress;

	public WebElement getRemoveAddress() {
		return removeAddress;
	}

	public WebElement getCancelAddress() {
		return cancelAddress;
	}

	public WebElement getDeleteAddress() {
		return DeleteAddress;
	}
	
	
}
