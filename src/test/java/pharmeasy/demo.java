package pharmeasy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class demo {
	
	WebDriver driver;
	@Test
	void basic() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://pharmeasy.in/cart?src=header");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.linkText("Doctor Consult")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.id("mobile")).sendKeys("9019748968");
//		driver.findElement(By.xpath("//div[@class='LoginDrawerV2_svgBlock__0L2_6']//*[name()='svg']")).click();
//		Thread.sleep(3000);
//		WebElement searchbar = driver.findElement(By.xpath("//span[@class='SearchStrip_placeholderText__m_WvS']"));
//		searchbar.click();
//		Thread.sleep(6000);
//		searchbar.sendKeys("Dolo650");
//		driver.findElement(By.xpath("//span[text()='Search']")).click();
		
//		driver.findElement(By.xpath("//span[@class='SearchStrip_placeholderText__m_WvS']")).sendKeys("Dolo650");
		
//		driver.findElement(By.xpath("//span[normalize-space()='Medicine']")).click();
//		Thread.sleep(3000);
//		WebElement search = driver.findElement(By.xpath("(//span[@class='SearchStrip_placeholderText__m_WvS SearchSectionV2_placeholderText___M4Kx'])[1]"));
//		search.click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Dolo 650");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//div[@class='ClickableElement_clickable__Jf7tu Typeahead_searchIcon__pe6m9']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//h1[text()='Dolo 650mg Strip Of 15 Tablets']/../../..//button[@id='proceed']")).click();
//		driver.findElement(By.xpath("//li[@data-value='1']")).click();
//		driver.findElement(By.xpath("//span[text()='View Cart']")).click();
//		//input[@type='text']
//		driver.quit();
         System.out.println(driver.getPageSource());
	}

}
