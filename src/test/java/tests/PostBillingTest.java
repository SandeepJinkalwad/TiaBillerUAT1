package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base.BaseDriver;
import base.BaseTest;
import pages.PostBilling;

public class PostBillingTest extends BaseTest
{
   WebDriver driver;
  @Test
  public void postbillingtest() throws InterruptedException
  {
	     PostBilling bill = new PostBilling(BaseDriver.driver);
	        bill.clickpost();
	        bill.practicename();
	        bill.serviceLocation();
	        bill.datefrom();
	        bill.search();
  }
}
