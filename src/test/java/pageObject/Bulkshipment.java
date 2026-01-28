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

public class Bulkshipment {

	public WebDriver driver;
	public WebDriverWait wait;
	
	public Bulkshipment(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);		
	}
	
	@FindBy(xpath ="//div[@class='sidebar-background']")
	WebElement menu;
	
	public void hoverMenu() {
		Actions act = new Actions(driver);
		act.moveToElement(menu).perform();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Bulk Shipment']")
	WebElement clkbulkShip;
	
	public void clkShipment() {
		wait.until(ExpectedConditions.elementToBeClickable(clkbulkShip)).click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Shipment Entry']")
	WebElement clkShipmentoption;
	
	public void clkShipmentOtion() {
		wait.until(ExpectedConditions.elementToBeClickable(clkShipmentoption)).click();
	}
	
	@FindBy(xpath = "//button[normalize-space()='Cancel']")
	WebElement cldcancelbtn;
	
	public void clkCancelBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(cldcancelbtn)).click();
	}
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement clnokBtn;
	
	public void clkOkBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clnokBtn)).click();
	}
	
	@FindBy(xpath = "//a[@type='button']")
	WebElement clkchoosepobtn;
	
	public void clkChoosePoBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkchoosepobtn)).click();
	}
	
	@FindBy(xpath = "//input[@id='searchPOInput']")
	WebElement enterSearchdata;
	
	public void enterValuesSearch() {
		wait.until(ExpectedConditions.elementToBeClickable(enterSearchdata)).sendKeys("PO-1161/ENES2324");
	}
	
	@FindBy(xpath = "//span[@id='selectAll_78295']")
	WebElement clkcheckbox;
	
	public void clkCheckboxBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkcheckbox)).click();
	}
	
	@FindBy(xpath = "//button[normalize-space()='Add Selected Purchase Orders']")
	WebElement clkaddbtn;
	
	public void clkAddPoBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkaddbtn)).click();
	}
	
	@FindBy(xpath = "//input[@value=' 0']")
	WebElement enterqty;
	
	public void enterQty() {
		wait.until(ExpectedConditions.elementToBeClickable(enterqty)).sendKeys("12");
	}
	
	@FindBy(xpath = "//i[@type='button']")
	WebElement clkpackingbtn;
	
	public void clkPackingBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkpackingbtn)).click();
	}
	
	@FindBy(xpath = "//input[@id='minCost']")
	WebElement enterbatch;
	
	public void enterBatchValue() {
		wait.until(ExpectedConditions.elementToBeClickable(enterbatch)).sendKeys("1");
	}
	
	@FindBy(xpath = "//button[@id='createRowsBtn']")
	WebElement clkgenerate;
	
	public void clkGenarateBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkgenerate)).click();
	}
	
	@FindBy(xpath = "//input[@id='lotQuantity']")
	WebElement clkqty;
	
	public void clkQty() {
		wait.until(ExpectedConditions.elementToBeClickable(clkqty)).sendKeys("12");
	}
	
	@FindBy(xpath = "//button[@id='packingSaveBtn']")
	WebElement clksave;
	
	public void clkSaveBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clksave)).click();
	}
	
//	@FindBy(css = "button[class='swal2-confirm swal2-styled']")
//	WebElement clkpopupbtn;
//	
//	public void clkPopupOkBtn() {
//		By clkPopupOkBtn = null;
//		wait.until(ExpectedConditions.elementToBeClickable(clkPopupOkBtn)).click();
//	}
	
	@FindBy(xpath = "//input[@id='lotNumber']")
	WebElement enterlot;
	
	public void enterLotNumber() {
		wait.until(ExpectedConditions.elementToBeClickable(enterlot)).sendKeys("122");
	}
	
	@FindBy(xpath = "//button[@onclick='closeModal()']")
	WebElement clkclobtn;
	
	public void clkCloseBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkclobtn)).click();
	}
	
	public void scrollDownByPixels(int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, " + pixels + ")");
    }
	
	@FindBy(xpath = "//div[@class='card card-animate PendingShipment']//div[@class='card-body']")
	WebElement clkpendingcard;
	
	public void clkPendingCard() {
		wait.until(ExpectedConditions.elementToBeClickable(clkpendingcard)).click();
	}
	
	@FindBy(xpath = "//button[@class='btn-close text-reset']")
	WebElement clkcloseicon;
	
	public void clkCloseIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(clkcloseicon)).click();
	}
	
}
