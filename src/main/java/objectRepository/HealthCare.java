package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HealthCare {
	
	WebDriver driver;

	public HealthCare(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Health Food and Drinks")
	private WebElement foodAndDrinks;
	
	
	
	public WebElement getFoodAndDrinks() {
		return foodAndDrinks;
	}

	public void setFoodAndDrinks(WebElement foodAndDrinks) {
		this.foodAndDrinks = foodAndDrinks;
	}

	@FindBy(linkText = "Honey")
	private WebElement honey;

	public WebElement getHoney() {
		return honey;
	}

	
	

}
