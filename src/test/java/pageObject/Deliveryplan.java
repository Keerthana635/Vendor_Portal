package pageObject;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Deliveryplan {

	public WebDriver driver;
	public WebDriverWait wait;
	
	public Deliveryplan(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='sidebar-background']")
	WebElement menu;
	
	@FindBy(xpath = "//span[normalize-space()='Delivery Plan']")
	WebElement clkdeliveryplan;
	
	@FindBy(xpath = "//a[@class='btn bg-primary text-white']")
	WebElement clkorderBtn;
	
	@FindBy(xpath = "//button[normalize-space()='Add Selected Purchase Orders']")
	WebElement clkaddbtn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement clkokbtn;
	
	@FindBy(xpath= "//input[@id='searchPOInput']")
	WebElement clksearchfield;
	
	@FindBy(xpath = "//button[@onclick='closechoosePurchaseOrderPopup()']")
	WebElement clkclosebtn;
	
	@FindBy(xpath ="//span[@id='selectAll_79043']")
	WebElement clkcheckbox;
	
	@FindBy(xpath = "//div[@class='card d-flex align-items-lg-center flex-lg-row flex-column gap-2 p-2']//div[@class='d-flex gap-0']//div[1]")
	WebElement clkBackbtn;

	
	public void hoverMenu() {
		Actions act = new Actions(driver);
		act.moveToElement(menu).perform();
	}
	
	public void clkDelPlan() {
		wait.until(ExpectedConditions.visibilityOf(clkdeliveryplan));
		clkdeliveryplan.click();
	}
	
	public void clkDelPlanBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkorderBtn)).click();
	}
	
	
	public void clkAddBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkaddbtn)).click();
	}
	
	public void clkWarnOkBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkokbtn)).click();
	}
	
	
	public void clksearch() {
		wait.until(ExpectedConditions.visibilityOf(clksearchfield)).sendKeys("PO-0193-2025");
	}
	
	public void clkCloseBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkclosebtn)).click();
	}
	
	public void clkCheckbox() {
		wait.until(ExpectedConditions.visibilityOf(clkcheckbox)).click();
		
	}
	
	public void clkBackBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkBackbtn)).click();
	}

	
//	public void scrollToElement(WebElement element) {
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", element);
//	}
	
	public void scrollDownByPixels(int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, " + pixels + ")");
    }
	
}
