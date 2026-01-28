package testcases;

import java.time.Duration;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObject.FOBCourier;

public class FOB_Courier extends BaseClass {

	FOBCourier fobcourier;
	
	@Test
	
	public void FOBCourier() throws InterruptedException {
		
		performLogin();
		
		fobcourier = new FOBCourier(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		fobcourier.hoveMenu();
		Thread.sleep(3000);
		fobcourier.clkFobShip();
		Thread.sleep(3000);
		fobcourier.clkOption();
		Thread.sleep(3000);
		fobcourier.clkSearch();
		Thread.sleep(3000);
		fobcourier.clkAddCourierbtn();
		Thread.sleep(3000);
		fobcourier.clkCourierNumber();
		Thread.sleep(3000);
		fobcourier.clkAwbNo();
		Thread.sleep(3000);
		fobcourier.clkCourierDate();
		Thread.sleep(3000);
		fobcourier.clkNextbtn();
		Thread.sleep(3000);
		fobcourier.SelectDate();
		Thread.sleep(3000);
		fobcourier.SelectPartner();
		Thread.sleep(3000);
		fobcourier.ClkCloseBtn();
		
		
		
	}
}
