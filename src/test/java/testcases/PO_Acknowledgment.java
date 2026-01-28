package testcases;

import java.time.Duration;

import org.testng.annotations.Test;
import base.BaseClass;
import pageObject.PoAcknowledgment;

public class PO_Acknowledgment extends BaseClass{
	
	PoAcknowledgment Poack;
	
	@Test
	public void PoAcknowledgment () throws InterruptedException {
		
		performLogin();
		
		Poack = new PoAcknowledgment(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Poack.hoverMenu();
		Poack.clkPo();
		Thread.sleep(3000);
		Poack.dropdownSelection();
		Thread.sleep(3000);
		Poack.selectTodayDate();
		Thread.sleep(3000);
		Poack.selectAcceptCard();
		Thread.sleep(3000);
		Poack.selectRejectCard();
	}
	

}
