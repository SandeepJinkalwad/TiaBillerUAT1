package tests;

import java.awt.AWTException;
import java.io.IOException;

import org.testng.annotations.Test;

import base.BaseDriver;
import base.BaseTest;
import pages.EmailLogin;
import pages.EmailTextCopy;

public class EmailLogintestTestTest extends BaseTest {

  @Test
  public void loginTestTestTest() throws IOException, AWTException, InterruptedException
  {
    EmailTextCopy copy = new EmailTextCopy(BaseDriver.driver);
    copy.loginAndExtractEmail("sandyjacks2005@gmail.com", "Vaishu@1234");
  }
//  @Test
//  public void loginTestTestTest1() throws IOException
//  {
//    EmailLogin copy = new EmailLogin(BaseDriver.driver);
//    copy.loginAndPasteMailToChatGPT("sandyjacks1995@gmail.com", "Vaishu@1234");
//  }
}
