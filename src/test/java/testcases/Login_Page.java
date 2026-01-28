package testcases;

import org.testng.annotations.Test;
import base.BaseClass;

public class Login_Page extends BaseClass {

	@Test
	public void Loginpage() throws InterruptedException {

		performLogin();

		Thread.sleep(3000);

		System.out.println("Login test completed.");

	}

}

//Loginpage login = new Loginpage(driver);
//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//
//String username = readConfig.getnewUseremail();
//String password = readConfig.getuserPassword();
//
//login.setEmail(username);
//login.setPassword(password);
//login.loginBtn();
//
