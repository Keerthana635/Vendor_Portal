package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FOBCourier {

	public WebDriver driver;
	public WebDriverWait wait;
	
	public FOBCourier(WebDriver driver) {
		this.driver= driver;
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements( driver, this);
	}
	
	@FindBy(xpath= "//div[@class='sidebar-background']")
	WebElement menu;
	
	public void hoveMenu() {
		Actions act = new Actions(driver);
		act.moveToElement(menu).perform();
	}
	
	
	@FindBy(xpath = "//span[normalize-space()='FOB Shipment']")
	WebElement clkfobship;
	
	public void clkFobShip() {
		wait.until(ExpectedConditions.elementToBeClickable(clkfobship)).click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='FOB Courier Entry']")
	WebElement clkfobCourieroptn;
	
	public void clkOption() {
		wait.until(ExpectedConditions.elementToBeClickable(clkfobCourieroptn)).click();
	}
	
	@FindBy(xpath = "//input[@id='search-options']")
	WebElement clksearch;
	
	public void clkSearch() {
		wait.until(ExpectedConditions.elementToBeClickable(clksearch)).click();
		clksearch.sendKeys("227");
	}
	
	@FindBy(xpath = "//button[normalize-space()='| Add courier']")
	WebElement clkAddbtn;
	
	public void clkAddCourierbtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkAddbtn)).click();
	}
	
	@FindBy(xpath = "//input[@id='crNumberInput']")
	WebElement entercourierNumber;

	public void clkCourierNumber() {
		wait.until(ExpectedConditions.elementToBeClickable(entercourierNumber)).click();
		entercourierNumber.sendKeys("Courier123");
	}
	
	@FindBy(xpath = "//input[@id='awbNumberInput']")
	WebElement enterawbnu;
	
	public void clkAwbNo() {
		wait.until(ExpectedConditions.elementToBeClickable(enterawbnu)).click();
		enterawbnu.sendKeys("AWB23233");
	}
	
	@FindBy(xpath = "//input[@class='form-control form-control input']")
	WebElement clkcourierdate;
	
	public void clkCourierDate() {
		wait.until(ExpectedConditions.elementToBeClickable(clkcourierdate)).click();
	}
	
	@FindBy(xpath = "//div[@class='flatpickr-calendar animate open arrowTop arrowLeft']//span[@class='flatpickr-next-month']//*[name()='svg']")
	WebElement clknextBtn;
	
	public void clkNextbtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clknextBtn)).click();
	}
	
	@FindBy(xpath = "//span[@aria-label='November 27, 2025']")
	WebElement selectdate;
	
	public void SelectDate() {
		wait.until(ExpectedConditions.elementToBeClickable(selectdate)).click();
	}
	
	@FindBy(xpath = "//select[@id='courierNameList']")
	WebElement clkpartner;
	
	public void SelectPartner() {
		wait.until(ExpectedConditions.elementToBeClickable(clkpartner)).click();
		
		Select select = new Select(clkpartner);
		select.selectByVisibleText("International Courier");
	}
	
	@FindBy(xpath = "//div[@class='mt-3']//button[@id='reset-layout']")
	WebElement clkclosebtn;
	
	public void ClkCloseBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clkclosebtn)).click();
	}

}
