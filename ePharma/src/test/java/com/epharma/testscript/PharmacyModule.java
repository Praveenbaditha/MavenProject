package com.epharma.testscript;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PharmacyModule {

	@Test
	public void orderMedicine()
	{
		Reporter.log("Medicines ordered",true);
	}
}
