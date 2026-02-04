package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base.BaseDriver;
import base.BaseTest;
import pages.PreBilling;

public class PreBillingTest extends BaseTest
{
	 WebDriver driver;
	@Test 
public void prebillingtest() throws InterruptedException
{
  PreBilling billing = new PreBilling(BaseDriver.driver);
  billing.clickpre();
  billing.practicename();
  billing.serviceLocation();
  billing.datefrom();
  billing.search();
}
}
