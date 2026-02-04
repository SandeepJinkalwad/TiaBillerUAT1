package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BasePage;
import utils.UiStability;
import utils.WaitUtils;

public class ERA extends BasePage {

	WebDriver driver;
	WebDriverWait wait;
	WebElement select;
	
			 public ERA(WebDriver driver) 
			    {
			        this.driver = driver;
			        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			    }
				public void clickERA()
				{
					log.info("Clicking the ERA Btn");
	
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
					WaitUtils.stabilizeUI(driver);
					select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button']//a)[4]"))));
					new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//					.click();
					//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[2]"))).click();
				
					WaitUtils.javascriptexecutor(driver, select);
					log.info("Clicked the ERA Btn");
				}
				
				public void practicename() 
				{
					log.info("Selecting the PracticeName");
			
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
					WaitUtils.stabilizeUI(driver);
					select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[12]"))));
					 UiStability.waitForUiToStabilize(driver,select);
					select.click();
					//select.click();
					
						List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
						for (WebElement o : opts) 
						{
							System.out.println(o.getText());
						}

						wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Original')]"))).click();
						log.info("Selected the Practice Name");
				}
						
				public void RSince()
				{
					log.info("Clearing the Received Since Field");
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
					WaitUtils.stabilizeUI(driver);
					WebElement parent = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiInputBase-adornedEnd css-2bw2bj']")));
					new Actions(driver).moveToElement(parent).perform();
					WebElement child=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[13]"))));
					new Actions(driver).moveToElement(child).pause(Duration.ofMillis(100)).click().perform();
					
				    log.info("Cleared the Received Since Field");
				}
				
				public void status()
				{
					log.info("Selecting the Status Field");
						wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
						WaitUtils.stabilizeUI(driver);
						select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[15]")));
						UiStability.waitForUiToStabilize(driver, select);
						select.click();
						
							List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
							
							for (WebElement o : opts) {
								System.out.println(o.getText());
							}
							WaitUtils.stabilizeUI(driver);
							wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Partially')]"))).click();
							log.info("Selected the Status Field ");
							
				}
		
              public void searchbtn() throws InterruptedException
            {
            	  log.info("Clicking the Search Button");
	                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
	                WaitUtils.stabilizeUI(driver);
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]"))).click();
	                log.info("Clicked the Search button");
	              
              }
              public void nextpage()
              {
            	  log.info("Clicking the Next Page Button");
	                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
	                WaitUtils.stabilizeUI(driver);
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='pagi-number']//following::button[1]"))).click();
	                log.info("Clicked the Next Page button");
              }
              
              public void clickdetailsBtn()
              {
            	  
            			  log.info("Clicking the details Btn");
      	                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
      	                WaitUtils.stabilizeUI(driver);
      	                select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@title='Details'])[5]"))));
      	              new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
      	                log.info("Clicked the details Btn");
              }
              public void clickviewBtn()
              {
            	  log.info("Clicking the view Button");
	                WaitUtils.stabilizeUI(driver);
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'View')]"))).click();
	               // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	                String parentWindow=driver.getWindowHandle();
	                wait.until(driver -> driver.getWindowHandles().size() > 1);

	                for (String window : driver.getWindowHandles()) {
	                    if (!window.equals(parentWindow)) {
	                        driver.switchTo().window(window);
	                        driver.close();
	                    }
	                }
	                log.info("Clicked the view button");
              }
              
              public void verifyERAbalance()
              {
            	  log.info("Verifying ERA Balance");
            	    By unpostAmt = By.xpath("(//td//span[contains(@class,'col-ellpsis')])[64]");
            	    By eraBalance = By.xpath("(//input[@class='MuiInputBase-input MuiOutlinedInput-input Mui-disabled MuiInputBase-inputSizeSmall css-165ron6'])[12]"); 
            	    
            	    // 1️⃣ Read table value (wait for text)
            	    String tableValue = wait.until(d -> {
            	        String txt = d.findElement(unpostAmt).getText();
            	        return (txt != null && !txt.trim().isEmpty()) ? txt.trim() : null;
            	    });

            	    // 2️⃣ Read input value
            	    String inputValue = wait.until(d -> {
            	        String val = d.findElement(eraBalance).getAttribute("value");
            	        return (val != null && !val.trim().isEmpty()) ? val.trim() : null;
            	    });
            	    // 3️⃣ Normalize currency (IMPORTANT)
            	    String cleanTable = tableValue.replaceAll("[^0-9.]", "");
            	    String cleanInput = inputValue.replaceAll("[^0-9.]", "");

            	    double tableAmount = Double.parseDouble(cleanTable);
            	    double inputAmount = Double.parseDouble(cleanInput);

            	    // 4️⃣ Assert (CORRECT)
            	    Assert.assertEquals(tableAmount,inputAmount,0.01,"ERA Balance mismatch (input=" + inputAmount + ", table=" + tableAmount + ")");

            	    log.info("Verified ERA Balance successfully");
            	}
              
              
              public void paidvalue()
              {
            	  log.info("Asserting the value");
                    WaitUtils.stabilizeUI(driver);
            	  By paidInput = By.name("paid");
            	 By paidCell  = By.xpath("//tr[@class='MuiTableRow-root pre-transaction css-1q2fxan']//following::td[2]");
            	//  By paidCell  = By.xpath("//tr[@class='MuiTableRow-root css-1q2fxan']//following::td[12]");
            	
            	  String inputValue = wait.until(d -> {
            		    String val = d.findElement(paidInput).getAttribute("value");
            		    return (val != null && !val.isEmpty()) ? val : null;
            		});
            		// 2️⃣ Wait until table cell text is rendered
            		wait.until(ExpectedConditions.visibilityOfElementLocated(paidCell));
            		String tableValue = driver.findElement(paidCell).getText().trim();
            		// 3️⃣ Compare & Assert
                     if (tableValue.equals(inputValue)) {
                    	    System.out.println("ASSERT PASSED: Input and table values match");
                    	} else {
                    	    Assert.fail("ASSERT FAILED: input=" + inputValue + ", table=" + tableValue);
                    	}
                     log.info("Asserted the value");
              }
              @SuppressWarnings("unlikely-arg-type")
			public void adjvalue()
              {
            	  log.info("Asserting the adj value");
            	  By paidInput = By.name("adj_amount");
            	  By paidInput2 = By.name("second_adj_amount");
            	 By ADJCell  = By.xpath("//tr[@class='MuiTableRow-root pre-transaction css-1q2fxan']//following::td[7]");
            	//By ADJCell=By.xpath("//tr[@class='MuiTableRow-root css-1q2fxan']//following::td[19]");
            	  String inputValue = wait.until(d -> {
            		    String val = d.findElement(paidInput).getAttribute("value");
            		    return (val != null && !val.isEmpty()) ? val : null;
            		});
            	  String inputValue2 = wait.until(d -> {
          		    String val = d.findElement(paidInput2).getAttribute("value");
          		    return (val != null && !val.isEmpty()) ? val : null;
          		});
            	// Convert to double
            	  double conadj = Double.parseDouble(inputValue);
            	  double secadj  = Double.parseDouble(inputValue2);
            	  // Sum
            	  double total = conadj + secadj;
            		// 2️⃣ Wait until table cell text is rendered
            		wait.until(ExpectedConditions.visibilityOfElementLocated(ADJCell));
            		String tableValue = driver.findElement(ADJCell).getText().trim();
            		double adjus = Double.parseDouble(tableValue);
            		// 3️⃣ Compare & Assert
            		Assert.assertEquals(adjus,total,0.01,"Mismatch: calculated=" + total + ", table=" + adjus);
                     log.info("Asserted the adj value successfully");
              }
            public void patientrespon()
            {
          	  log.info("Asserting the PR value");
          	  By PR1 = By.name("deductible_total");
          	  By PR2 = By.name("coinsurance_total");
          	  By PR3 = By.name("copay_total");
          	  By PRCell  = By.xpath("//tr[@class='MuiTableRow-root pre-transaction css-1q2fxan']//following::td[14]");
          	
          	  String inputValue1 = wait.until(d -> {
          		    String val = d.findElement(PR1).getAttribute("value");
          		    return (val != null && !val.isEmpty()) ? val : null;
          		});
          	  String inputValue2 = wait.until(d -> {
        		    String val = d.findElement(PR2).getAttribute("value");
        		    return (val != null && !val.isEmpty()) ? val : null;
        		});
          	 String inputValue3 = wait.until(d -> {
     		    String val = d.findElement(PR3).getAttribute("value");
     		    return (val != null && !val.isEmpty()) ? val : null;
     		});
          	// Convert to double
          	  double deduc = Double.parseDouble(inputValue1);
          	  double coins  = Double.parseDouble(inputValue2);
          	  double copay  = Double.parseDouble(inputValue3);
          	  // Sum
          	  double total = deduc + coins + copay;
          		// 2️⃣ Wait until table cell text is rendered
          		wait.until(ExpectedConditions.visibilityOfElementLocated(PRCell));
          		String tableValue = driver.findElement(PRCell).getText().trim();
          		double PR = Double.parseDouble(tableValue);
          		// 3️⃣ Compare & Assert
          		Assert.assertEquals(PR,total,0.01,"Mismatch: calculated=" + total + ", table=" + PR);
                   log.info("Asserted the PR value successfully");
            }
				}

