package tests;

import java.awt.AWTException;
import java.time.Duration;

//import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;

import base.BaseDriver;
import base.BaseTest;
import pages.AddClaim;
import pages.Collection;
import pages.CreateClaim;
import pages.ERA;
import pages.LoginPage;
import pages.PostBilling;
import pages.PreBilling;
//import utils.Config;
import utils.Config;

public class LoginTest extends BaseTest  {

	
	WebDriver driver;
	 private static final Logger log =
	            LoggerFactory.getLogger(LoginTest.class);

    @Test(priority=1)
    public void loginTest() throws InterruptedException 
    {
     log.info("Starting Login Test");
     LoginPage page = new LoginPage(BaseDriver.driver);
     page.doLogin("jayrambv2", "Jayaram@54321");
     log.info("Login Test Completed");
    }
  @Test(priority=2)
  public void addclaim() throws InterruptedException, AWTException
  {
	     AddClaim bill = new AddClaim(BaseTest.driver);
	    
	     bill.clickclaim();
	     bill.practicename();
	     bill.datefrom();
	     bill.search();
	  //   bill.todate();
	     bill.addclaim();
	     bill.patientdetail();
	     bill.EditBasicDetails();
	     bill.addsuffix();
	     bill.addrace();
	     bill.addethinicity();
	     bill.addlanguage();
	     bill.addreligion();
	     bill.priadd();
	     bill.enteraddress();
	     bill.save();
	     bill.reimbursement();
	     bill.clickedit();
	     bill.browsebtn();
	     bill.filldetails();
	     bill.effectivedate();
	     bill.expirydate();
	     bill.policyandgroup();
	     bill.plantype();
	     bill.subdetails();
	     bill.relationship();
	     bill.save();
	     bill.reimbursement();
	     bill.primins();
	     bill.insdetail();
	     bill.chargecapture();
	     bill.LOS1();
	     bill.LOS2();
	     bill.selectaction();
	     bill.save();
	     Collection collect = new Collection(BaseTest.driver);
   	     collect.clickcollection();
   	     collect.addnew();
   	     collect.addpayment();

         String payor = bill.insdetail();
   	     collect.selectpayor(payor);
   	     collect.upload();
  }
//  @Test(priority=3)
//	     public void collection() throws InterruptedException, AWTException
//	     {
//	   	     AddClaim bill = new AddClaim(BaseTest.driver);
//	   	    
//	        
//	     }
}
    
//  @Test(priority=2)
//    public void createclaimtest() throws InterruptedException 
//    {
//	    
//	   CreateClaim name = new CreateClaim(BaseDriver.driver);
//	   name.clickclaim();
//       name.practicename();
//       name.datefrom();
//       name.search();
//       name.serviceLocation();
//       name.patientname();
//       name.search();   
//       name.viewall();
//       name.addclaim();
//       name.EditBasicDetails();
//       name.priadd();
//       name.Insurance();
//       name.savedetail();
//       name.reimbursement();
//       name.primins();
//       name.chargecapture();
//       name.LOS1();
//       name.selectaction();
//       name.save();
//name.doctorname();
    
    //  edit.Gurdetails();
     
//      name.LOS2();
//      name.LOS3();
//   
//    name.LOS4();
//      name.LOS5();
   
     //}
 
//    @Test(priority=4)
//    public void postbillingtest() throws InterruptedException
//    {
//  	     PostBilling bill = new PostBilling(BaseTest.driver);
//  	        bill.clickpost();
//  	        bill.practicename();
//  	        bill.serviceLocation();
//  	        bill.datefrom();
//  	        bill.search();
//    }
//    @Test(priority=5)
//    public void eratest() throws InterruptedException
//    {
//  	  ERA select = new ERA(BaseDriver.driver);
//  	  select.clickERA();
//  	  select.practicename();
//  	  select.RSince();
//  	  select.status();
//  	  select.searchbtn();
//  	 // select.nextpage();
//  	  select.clickdetailsBtn();
// 
//  	  select.paidvalue();
//  	  select.adjvalue();
//  	  select.patientrespon();
// 	  select.verifyERAbalance();
// 	  select.clickviewBtn();
//
//    }
    






