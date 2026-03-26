package com.Tests;
import org.testng.annotations. Test;

import com.Pages.Loginpage;
import com.Utilities. DPExcel;
public class LoginTests extends Basetest {
	@Test(description = "Verify Login Page Title") 
	public void verifyLoginpage() {
		Loginpage objLogin = new Loginpage(getDriver());
		objLogin.verifyPageTitle(); }

//Data Driven + Parallel Login Test
	@Test(dataProvider = "excelData", dataProviderClass = DPExcel.class, description
			="Login Test with multiple credentials from Excel")
	public void loginTest(String username, String password) {
		Loginpage objLogin = new Loginpage(getDriver());

// Perform login
		objLogin.login(username, password);

// Smart validation (handles both cases) 
		if (username.equalsIgnoreCase("Admin")) {
			objLogin.verifyDashboard(); }
		else {
			objLogin.verifyErrorMessage();
		}
		}
	}

