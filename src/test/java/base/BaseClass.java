package base;

import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObject.Loginpage;
import utilities.ReadConfig;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class BaseClass {

	public WebDriver driver;
	public ReadConfig readConfig;

	@BeforeClass
	public void setUp() throws InterruptedException {

		System.setProperty("webdriver.edge.driver", "E:\\Keerthana\\eclipse\\msedgedriver.exe");
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--start-maximized");
		driver = new EdgeDriver(options);
		System.out.println("Edge is started successfully");

//		System.setProperty("webdriver.chrome.driver", "E:\\Keerthana\\eclipse\\chromedriver.exe");
//		WebDriver driver = new ChromeDriver();

//	    WebDriverManager.chromedriver().setup();
//		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--remote-allow-origins=*");
//		options.addArguments("--disable-notifications");
//		options.addArguments("--start-maximized");

//		WebDriverManager.edgedriver().setup();
//		WebDriver driver = new EdgeDriver();
//
//
//		
//		driver = new ChromeDriver(options);
//		
		// System.out.println("Chrome is started successfully");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://192.168.104.159:85/identity/account/Login");
		readConfig = new ReadConfig(); // object creation

	}

	public void performLogin() {
		Loginpage login = new Loginpage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		String username = readConfig.getnewUseremail();
		String password = readConfig.getuserPassword();

		login.setEmail(username);
		login.setPassword(password);
		login.loginBtn();

		try {
			Thread.sleep(3000); // ideally use WebDriverWait
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

//	@AfterClass
//	public void downUp() {
//		driver.quit();
//		System.out.println("BSF testing is completed");
//	
//	
//	}

}

//Loginpage login = new Loginpage(driver);
//
//login.setEmail(readConfig.getnewUseremail());
//login.setPassword(readConfig.getuserPassword());
//login.loginBtn();
//
