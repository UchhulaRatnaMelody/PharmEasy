package genericUtility;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public WebDriver driver;

	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	
	//explicit wait
	public void EleToDisplay(WebElement ele, WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	
	public void EleToVisible(WebElement ele, WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public void moveToEle(WebElement ele,WebDriver driver) {
		Actions act = new Actions(driver);
		act.moveToElement(ele).perform();	
	}
	
	public void moveByOffSet(int x, int y, WebDriver driver) {
		Actions act = new Actions(driver);
		act.moveByOffset(x, y).perform();;
		
	}
	public void scrollToEle(WebElement ele,WebDriver driver) {
		Actions act = new Actions(driver);
		act.scrollToElement(ele).perform();
	}
	

	public void explicitWait(WebDriver driver, WebElement element, int timeoutInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeoutInSeconds));
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	

	public void scrollIntoView(WebDriver driver, WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", element);
	}



}
