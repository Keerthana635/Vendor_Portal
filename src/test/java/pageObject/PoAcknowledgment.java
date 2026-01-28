package pageObject;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PoAcknowledgment {

	public WebDriver driver;
	public WebDriverWait wait;
	
	public PoAcknowledgment(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);		
	}
	
	@FindBy(xpath = "//div[@class='sidebar-background']")
	WebElement menu;
	
	@FindBy(xpath = "//span[@class='Mobile_Menutext']")
	WebElement clkPo;
	
	@FindBy(id = "choices-single-default")
	WebElement dropdown;
	
	@FindBy(xpath = "//body/div[@id='layout-wrapper']/div[@class='main-content']/div[@class='page-content']/div[@class='container-fluid']/div/div[@class='row']/div[2]")
	WebElement acceptCard;
	
	@FindBy(xpath = "//body/div[@id='layout-wrapper']/div[@class='main-content']/div[@class='page-content']/div[@class='container-fluid']/div/div[@class='row']/div[3]/div[1]/div[1]")
	WebElement rejectCard;
	
	public void hoverMenu() {
		Actions act = new Actions(driver);
		act.moveToElement(menu).perform();	
	}
	
	public void clkPo() {
		wait.until(ExpectedConditions.visibilityOf(clkPo));
		clkPo.click();
	}
	
	public void dropdownSelection() {
			
		wait.until(ExpectedConditions.visibilityOf(dropdown));
		dropdown.click();
		
		
		
//		List<WebElement> twoweeksSelect = driver.findElements(By.xpath("//select[@id='choices-single-default']"));
//			for(WebElement selectdate : twoweeksSelect) {
//				if(selectdate.getText().trim().contains("Today"));
//				selectdate.click();
//				break;
//			}
			
		}
	
	public void selectTodayDate() {
		Select select = new Select (dropdown);
		select.selectByVisibleText("Today");
	}
	
	public void selectAcceptCard() {
		wait.until(ExpectedConditions.visibilityOf(acceptCard)).click();
	}
	
	public void selectRejectCard() {
		wait.until(ExpectedConditions.visibilityOf(rejectCard)).click();
	}

}
	
