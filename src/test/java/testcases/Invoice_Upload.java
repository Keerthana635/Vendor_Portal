package testcases;

import java.time.Duration;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObject.Invoiceupload;

public class Invoice_Upload extends BaseClass {

	Invoiceupload invoiceupload;
	
	@Test
	public void Invoiceupload() throws InterruptedException {
		
		performLogin();	
		
		invoiceupload = new Invoiceupload(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		invoiceupload.hoverMenu();
		Thread.sleep(3000);
		invoiceupload.clkbulkOption();
		Thread.sleep(3000);
		invoiceupload.clkUploadOption();
		Thread.sleep(6000);
		invoiceupload.dropdownSelection();
		Thread.sleep(6000);
		invoiceupload.selectTodayDate();
		Thread.sleep(9000);
		invoiceupload.selectClkCompanyName();
		Thread.sleep(3000);
		invoiceupload.selectCompanyValues();
		Thread.sleep(3000);
		invoiceupload.clkCloseIcon();
		Thread.sleep(3000);
		invoiceupload.clkEditBtn();
		Thread.sleep(3000);
		invoiceupload.clkOkBtn();
	}
	
	
	
	
}
