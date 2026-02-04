package tests;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.model.Test;

import base.BaseDriver;
import base.BaseTest;
import pages.ERA;

public class ERATest extends BaseTest
{
	WebDriver driver;
//t(dependsOnGroups = "login")
  public void eratest() throws InterruptedException
  {
	  ERA select = new ERA(BaseDriver.driver);
	  select.clickERA();
	  select.practicename();
	  select.RSince();
	  select.status();
	  select.searchbtn();
	  select.clickdetailsBtn();

  }
	
}
