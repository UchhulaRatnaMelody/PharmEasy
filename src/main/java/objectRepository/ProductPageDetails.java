package objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class ProductPageDetails {
	WebDriverUtility wdu;
	WebDriver driver;
	public ProductPageDetails(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public void getAddToCartButton(String medicineName,String quantity) {
		wdu = new WebDriverUtility();
		String dynamicXpath = String.format("//h1[text()='%s']/../../..//button[@id='proceed']", medicineName);
        WebElement addtoBtn = driver.findElement(By.xpath(dynamicXpath));
        addtoBtn.click();
	    String dynamicValue = String.format("//li[@data-value='%s']",quantity);
	    driver.findElement(By.xpath(dynamicValue)).click();      
	}
	
	//locating search in product page
	@FindBy(xpath = "//input[@placeholder='Search medicines/Healthcare products']")
	private WebElement searchBarInProd;
	
	//click on search btn
	@FindBy(xpath = "//div[@class='ClickableElement_clickable__Jf7tu Typeahead_searchIcon__pe6m9']")
	private WebElement searchicon;
	
	public WebElement getSearchicon() {
		return searchicon;
	}

	public WebElement getSearchBarInProd() {
		return searchBarInProd;
	}
	
	//add to cart btn
	@FindBy(xpath = "(//h1[@class=\"ProductCard_medicineName__Uzjm7\"]/../../..//button[@id='proceed'])[1]")
	private WebElement addToCart;
	
	//select quantity
	@FindBy(xpath = "//li[@data-value='3']")
	private WebElement quantity;
	
	public WebElement getAddToCart() {
		return addToCart;
	}

	public WebElement getQuantity() {
		return quantity;
	}

	//view cart btn in product page
	@FindBy(xpath = "//span[text()='View Cart']")
	private WebElement viewcart;
	
	public WebElement getViewcart() {
		return viewcart;
	}
	
	//remove icon in cart
	@FindBy(xpath = "(//p[@class='ProductCard_name__mz4dT ProductCard_nppItemName__MeHmW']/..//div[@class='ProductCard_iconContainer__br1c3'])")
	private WebElement removeIcon;
	
	@FindBy(xpath = "//span[text()='Remove']")
	private WebElement remove;
	
	
	public WebElement getRemoveIcon() {
		return removeIcon;
	}


	public WebElement getRemove() {
		return remove;
	}
	
	@FindBy(xpath = "(//p[@class='ProductCard_name__mz4dT ProductCard_removeItemName__w3O1f ProductCard_nppItemName__MeHmW'])[1]/../../../../..//*[name()='svg']")
	private WebElement closeRemovePopUp;
	
	public WebElement getCloseRemovePopUp() {
		return closeRemovePopUp;
	}


	@FindBy(xpath = "//p[@class='ProductCard_name__mz4dT ProductCard_removeItemName__w3O1f ProductCard_nppItemName__MeHmW']")
	private WebElement Title;
	
	public String getTilte() {
		return Title.getText();
	}
	
	@FindBy(xpath = "//div[@aria-haspopup='listbox']")
	private WebElement remQty;
	
	public WebElement getRemQty() {
		return remQty;
	}
	
    @FindBy(xpath = "//li[@data-value='1']")
    private WebElement removeQntyNum;
    
	public WebElement getRemoveQntyNum() {
		return removeQntyNum;
	}
	
	@FindBy(xpath = "(//div[@class='ProductCard_productName__nWQ3x'])[1]")
	private WebElement productName;
	
	public WebElement getProductName() {
		return productName;
	}
	
	@FindBy(xpath = "(//div[@class='QuantitySelector_quantitySelectorContainer___kAMV'])[1]")
	private WebElement cartButton;
	
	public WebElement getCartButton() {
		return cartButton;
	}
	
	@FindBy(xpath = "//span[contains(text(),'Items in your Cart')]")
	private WebElement message;
	public WebElement getMessage() {
		return message;
	}

}
