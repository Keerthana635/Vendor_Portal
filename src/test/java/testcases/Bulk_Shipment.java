package testcases;

import java.time.Duration;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObject.Bulkshipment;

public class Bulk_Shipment extends BaseClass {

	Bulkshipment bulkshipment;
	
	@Test
	public void Bulkshipment() throws InterruptedException {
		
		performLogin();
		
		bulkshipment = new Bulkshipment(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		bulkshipment.hoverMenu();
		Thread.sleep(3000);
		bulkshipment.clkShipment();
		Thread.sleep(3000);
		bulkshipment.clkShipmentOtion();
		Thread.sleep(3000);
		bulkshipment.clkCancelBtn();
		Thread.sleep(3000);
		bulkshipment.clkOkBtn();
		Thread.sleep(3000);
		bulkshipment.clkChoosePoBtn();
		Thread.sleep(3000);
		bulkshipment.enterValuesSearch();
		Thread.sleep(3000);
		bulkshipment.clkCheckboxBtn();
		Thread.sleep(3000);
		bulkshipment.clkAddPoBtn();
		Thread.sleep(3000);
		bulkshipment.enterQty();
		Thread.sleep(3000);
		bulkshipment.clkPackingBtn();
		Thread.sleep(3000);
		bulkshipment.enterBatchValue();
		Thread.sleep(3000);
		bulkshipment.clkGenarateBtn();
		Thread.sleep(3000);
		bulkshipment.clkQty();
		Thread.sleep(3000);
		bulkshipment.clkSaveBtn();
		Thread.sleep(3000);
		bulkshipment.clkOkBtn();
		Thread.sleep(3000);
		bulkshipment.enterLotNumber();
		Thread.sleep(3000);
		bulkshipment.clkSaveBtn();
		Thread.sleep(3000);
		bulkshipment.clkOkBtn();
		Thread.sleep(3000);
		bulkshipment.scrollDownByPixels(500);
		Thread.sleep(3000);		
		bulkshipment.clkCloseBtn();
		Thread.sleep(3000);
		bulkshipment.clkOkBtn();
		Thread.sleep(3000);
		bulkshipment.clkPendingCard();
		Thread.sleep(3000);
		bulkshipment.clkCloseIcon();
	}
}
