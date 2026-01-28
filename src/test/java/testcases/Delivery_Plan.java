package testcases;

import java.time.Duration;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObject.Deliveryplan;

public class Delivery_Plan extends BaseClass {
	
	Deliveryplan delplan;
	
	@Test
	public void Deliveryplan () throws InterruptedException {
		
		performLogin();
				
		delplan = new Deliveryplan(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		delplan.hoverMenu();
		Thread.sleep(3000);
		delplan.clkDelPlan();
		Thread.sleep(3000);
		delplan.clkDelPlanBtn();
		Thread.sleep(3000);
		delplan.clkAddBtn();
		Thread.sleep(3000);
		delplan.clkWarnOkBtn();
		Thread.sleep(3000);
		//delplan.clksearch();
		Thread.sleep(5000);
		//delplan.clkCloseBtn();
		Thread.sleep(3000);		
		delplan.clkCheckbox();
		Thread.sleep(3000);
		delplan.clkAddBtn();
		Thread.sleep(3000);
		//delplan.scrollToElement(null);
		//delplan.clkClobtn();
		delplan.scrollDownByPixels(500);
		Thread.sleep(3000);
		delplan.clkBackBtn();
	
	}
	

}