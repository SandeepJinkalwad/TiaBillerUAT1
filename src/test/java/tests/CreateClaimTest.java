package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base.BaseDriver;
import base.BaseTest;
import pages.CreateClaim;

public class CreateClaimTest extends BaseTest 
{
    
	WebDriver driver;
   
	//@Test(dependsOnGroups = "login")
	public void createclaimtest() throws InterruptedException
   {
	      
	   CreateClaim name = new CreateClaim(BaseDriver.driver);
        name.practicename();
        name.datefrom();
        name.search();
       // name.serviceLocation();
        name.patientname();
       // name.doctorname();
        name.search();   
        name.viewall();
        name.addclaim();
        name.EditBasicDetails();
        name.priadd();
        name.Insurance();
     //  edit.Gurdetails();
       name.savedetail();
       name.reimbursement();
       name.primins();
       name.chargecapture();
       name.LOS1();
       name.LOS2();
       name.LOS3();
       name.LOS4();
       name.LOS5();
       name.selectaction();
       name.save();
	}
}
