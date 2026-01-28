package testcases;

import base.BaseClass;
import pageObject.FOBshipment;

import java.time.Duration;

import org.testng.annotations.Test;

public class FOB_Shipment extends BaseClass{

	FOBshipment fobship;	
	
	@Test
	public void FOBshipment() throws InterruptedException {
		
		performLogin();
		
		fobship = new FOBshipment(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		fobship.hoverMenu();
		Thread.sleep(3000);
		fobship.clkFobOption();
		Thread.sleep(3000);
		fobship.clkFOBAdvise();
		Thread.sleep(3000);
		fobship.clkAddFOBBtn();
		Thread.sleep(3000);
		fobship.clkSearch();
		Thread.sleep(5000);
		fobship.clkCheckBox();
		Thread.sleep(3000);
		fobship.clkAddbtn();
		Thread.sleep(3000);
		fobship.scrollDownByPixels(500);
		Thread.sleep(3000);
		fobship.clkCloseBtn();
		Thread.sleep(3000);
		fobship.clkOkBtn();
		
	}
}

