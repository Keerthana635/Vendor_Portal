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

public class FOBshipment {

	public WebDriver driver;
	public WebDriverWait wait;
	
	public FOBshipment(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='sidebar-background']")
	WebElement menu;
	
	@FindBy(xpath = "//span[normalize-space()='FOB Shipment']")
	WebElement clkfobship;
	
	@FindBy(xpath = "//a[normalize-space()='FOB Advise']")
	WebElement clkfobadvise;
	
	@FindBy(xpath = "//a[@type='button']")
	WebElement clkaddfobbtn;

	@FindBy(xpath = "//input[@id='searchPOInput']")
	WebElement searchfield;
	
	@FindBy(xpath = "//input[@id='chk_236544']")
	WebElement clkcheckbox;
	
	@FindBy(xpath = "//button[normalize-space()='Add Selected Purchase Orders']")
	WebElement clkaddbtn;
	
	@FindBy(xpath = "//button[@onclick='closeModal()']")
	WebElement clkclosebtn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement clkokbtn;

	
	public void hoverMenu() {
		Actions act = new Actions(driver);
		act.moveToElement(menu).perform();
		
	}
	
	public void clkFobOption() {
		wait.until(ExpectedConditions.visibilityOf(clkfobship)).click();
	}
	
	public void clkFOBAdvise() {
		wait.until(ExpectedConditions.visibilityOf(clkfobadvise)).click();
	}
	
	public void clkAddFOBBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkaddfobbtn)).click();
	}

	public void clkSearch() {
		wait.until(ExpectedConditions.visibilityOf(searchfield)).sendKeys("PO-0933-2024");
	}
	
	public void clkCheckBox() {
		wait.until(ExpectedConditions.visibilityOf(clkcheckbox));
		clkcheckbox.click();	
	}
	
	public void clkAddbtn() {
		wait.until(ExpectedConditions.visibilityOf(clkaddbtn)).click();
	}
	
	public void scrollDownByPixels(int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, " + pixels + ")");
    }
	
	public void clkCloseBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkclosebtn)).click();
	}
	
	public void clkOkBtn() {
		wait.until(ExpectedConditions.visibilityOf(clkokbtn)).click();
	}
}
