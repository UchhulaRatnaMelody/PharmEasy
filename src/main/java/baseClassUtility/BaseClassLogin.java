package baseClassUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.AddressPage;
import objectRepository.EditPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.UserPage;

public class BaseClassLogin {
	public WebDriver driver;
	public static WebDriver sDriver;//listeners
	PropertyFileUtility prop = new PropertyFileUtility();
	protected WebDriverUtility wdu = new WebDriverUtility();
	
	HomePage hp ;
	PropertyFileUtility pfu;
	LoginPage lp;
	AddressPage Ap;
	UserPage up;
	EditPage ep;
	
	
	@BeforeMethod
	  public void beforeMethod() throws IOException, InterruptedException {
		hp = new HomePage(driver);
		pfu = new PropertyFileUtility();
		lp = new LoginPage(driver);

		String phoneNo = pfu.readDataFromProperty("phone");
		hp.getLogin().click();
		lp.getMobile().sendKeys("7676785423");
		lp.getSendOPTBtn().click();
		Thread.sleep(20000);
		lp.getSendOPTBtn().click();
		
	  }

	  @AfterMethod
	  public void afterMethod() {
		 up = new UserPage(driver);
		 wdu = new WebDriverUtility();
		 WebElement LogOut = up.getUserLogOut();
		 wdu.moveToEle(LogOut, driver);
		 up.getLogOut().click();
	  }

	  @BeforeClass
	  public void beforeClass() throws IOException {
		  
		  //notification
		  ChromeOptions opt = new ChromeOptions();
		  opt.addArguments("--disable-notifications");
		  
		  String Browser = prop.readDataFromProperty("Browser");
		  String URL = prop.readDataFromProperty("url");
		  
		  //Cross browser testing
		  if(Browser.equalsIgnoreCase("edge")) {
			  driver = new EdgeDriver();
		  }
		  else if(Browser.equalsIgnoreCase("fire fox")) {
			  driver = new FirefoxDriver();
		  }
		  else {
			  driver = new ChromeDriver(opt);
		  }
		  sDriver = driver;
		  wdu.maximize(driver);
		  driver.get(URL);
		  
		  
		  
	  }

	  @AfterClass
	  public void afterClass() {
		  Reporter.log("------------Closing the WebBrowser----------");
//		  driver.quit();
	  }

	  @BeforeTest
	  public void beforeTest() {
		  Reporter.log("------------Pre Condition----------");
	  }

	  @AfterTest
	  public void afterTest() {
		  Reporter.log("----------Post Condition-----------");
	  }

	  @BeforeSuite
	  public void beforeSuite() {
		Reporter.log("---------DataBase Connectivity is established---------");  
	  }

	  @AfterSuite
	  public void afterSuite() {
		  
		  Reporter.log("---------DataBase disconnected--------");
	  }


}
