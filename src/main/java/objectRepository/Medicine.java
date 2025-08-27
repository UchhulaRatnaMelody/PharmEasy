package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Medicine {
    WebDriver driver;

    public Medicine(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[contains(text(),'Search for Medicines')]")
    private WebElement searchBoxClick;

    @FindBy(xpath = "//input[@type='text']")
    private WebElement searchInput;

    @FindBy(xpath = "//div[contains(@class,'Typeahead_searchIcon')]")
    private WebElement searchIcon;
  
    public void searchMedicine(String medicineName) {
        searchBoxClick.click();
        searchInput.sendKeys(medicineName);
        searchIcon.click();
    }
}
