package pageObject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Invoiceupload {

	public WebDriver driver;
	public WebDriverWait wait;
	
	public Invoiceupload(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='sidebar-background']")
	WebElement menu;
	
	public void hoverMenu() {
		Actions act = new Actions(driver);
		act.moveToElement(menu).perform();
   }
	
	@FindBy(xpath = "//span[normalize-space()='Bulk Shipment']")
	WebElement clkbulkoption;
	
	public void clkbulkOption() {
		wait.until(ExpectedConditions.elementToBeClickable(clkbulkoption)).click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Upload Invoice']")
	WebElement clkuploadinvoiceoption;
	
	public void clkUploadOption() {
		wait.until(ExpectedConditions.elementToBeClickable(clkuploadinvoiceoption)).click();
	}
	
//	@FindBy(xpath = "//body/div[@id='layout-wrapper']/div[@class='main-content']/div[@class='page-content']/div[@class='container-fluid']/div[@class='row']/div[@class='headertitle ']/div[@class='row d-flex mb-n1 mt-n2']/div[@class='row align-items-center']/div[@class='col-12 col-sm-6 gap-3']/div[@class='row float-end d-flex']/div[1]")
//	WebElement dropdownElement;
	
//	@FindBy(css = "div.option") // replace with correct CSS for options inside dropdown
//	List<WebElement> dateOptions;
	
//	public void selectDateFromDropdown(String visibleText) {
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    wait.until(ExpectedConditions.elementToBeClickable(dropdownElement));
//
//	    Select select = new Select(dropdownElement);
//	    select.selectByVisibleText(visibleText);
//	}
		
		
//		wait.until(ExpectedConditions.visibilityOfAllElements(dateOptions));
//		
//		for (WebElement option : dateOptions) {
//	        
//			if (option.getText().equals(dateText)) {
//	            option.click();
//	            break;
//	        }
//	    }
	
	
	@FindBy(id = "choices-single-default")
	WebElement dropdown;

    public void dropdownSelection() {
	
	wait.until(ExpectedConditions.visibilityOf(dropdown));
	dropdown.click();
    }
    
    public void selectTodayDate() {
		Select select = new Select (dropdown);
		select.selectByVisibleText("Last 6 Months");
	}
    
    @FindBy(id= "select2-filterBUName-container")
    WebElement selectName;
    
    public void selectClkCompanyName() {
    	wait.until(ExpectedConditions.visibilityOf(selectName));
    	selectName.click();
    }
    
    public void selectCompanyValues() {
    	WebElement option = driver.findElement(
    	        By.xpath("//*[text()='M/S.ENES TEXTILE MILLS']")
    	    );
    	    option.click();
    }
    
    @FindBy(xpath = "//*[@id=\"layout-wrapper\"]/div[4]/div/div/div[1]/div/div[2]/div/div[2]/div/span/span[1]/span/button")
    WebElement clkcloseicon;
    
    public void clkCloseIcon() {
    	wait.until(ExpectedConditions.visibilityOf(clkcloseicon)).click();
    }
    
    @FindBy(xpath = "//div[@class='main-content']//li[3]")
    WebElement clkeditbtn;
    
    public void clkEditBtn() {
    	wait.until(ExpectedConditions.visibilityOf(clkeditbtn)).click();
    	
    }
    
    @FindBy(xpath = "//div[@class='swal2-actions']")
    WebElement clkOkbtn;
    
    public void clkOkBtn() {
    	wait.until(ExpectedConditions.visibilityOf(clkOkbtn)).click();
    }
    
    
}


	
	
	


