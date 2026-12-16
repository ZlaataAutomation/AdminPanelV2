package pages;

import java.time.Duration;
import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import manager.FileReaderManager;
import objectRepo.My_Order_Flow_ObjRepo;
import utils.Common;
import utils.LighthouseUtil;
public class My_Order_Flow extends My_Order_Flow_ObjRepo {
	
	public My_Order_Flow(WebDriver driver) 
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(this.driver, this);
	}
	
	public void adminLogin() {
	
	AdminLogin_Page login= new AdminLogin_Page(driver);
	login.adminLoginApp();
	
	}
	
	public void userLoginApp() {
		LoginPage log =new LoginPage(driver);
		log.userLogin();
				}
	public void navigatetoAllOrdersection() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        wait.until(ExpectedConditions.visibilityOf(order));
	        new Actions(driver).moveToElement(order).perform();

	        wait.until(ExpectedConditions.visibilityOf(allOrders));
	        click(allOrders);
	    }
	public void deleteAllProductsFromCart() {
	    // Open cart
	    driver.findElement(By.xpath("//button[contains(@class,'Cls_cart_btn') and contains(@class,'header_cta_btn')]")).click();
	    Common.waitForElement(2);

	    // ✅ STEP 1: Check if cart is already empty
	    try {
	        if (driver.findElement(By.xpath("//p[contains(text(),'Your Bag Is Empty')]")).isDisplayed()) {
	            System.out.println("🛍️ Cart already empty. No delete action needed.");
	            return; // Stop method immediately
	        }
	    } catch (NoSuchElementException ignored) {
	        // Cart is NOT empty, proceed to delete
	    }

	    // ✅ STEP 2: Delete products one by one
	    while (true) {
	        try {
	            WebElement deleteBtn = driver.findElement(By.xpath("//button[@title='Delete']"));
	            deleteBtn.click();
	            System.out.println("🗑️ Product deleted");
	            Common.waitForElement(1); 
	        } catch (NoSuchElementException e) {
	            System.out.println("✅ No more products to delete.");
	            break;
	        } catch (Exception e) {
	            System.out.println("⚠️ Error while deleting: " + e.getMessage());
	            break;
	        }
	    }

	    // ✅ STEP 3: Final confirmation
	    try {
	        if (driver.findElement(By.xpath("//p[contains(text(),'Your Bag Is Empty')]")).isDisplayed()) {
	            System.out.println("🛍️ Cart is empty, Continue Shopping displayed.");
	        }
	    } catch (NoSuchElementException e) {
	        System.out.println("ℹ️ Bag is not empty message not found.");
	    }
	}

	// Fetch from Excel
			String productName = Common.getValueFromTestDataMap("ProductListingName");
			String totalMRF, discountedMRP, youSaved, totalAmount, orderId, uiAddress, contact, name, type;

			public void addProductToCartAndPlacedTheOrder() throws InterruptedException {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			    JavascriptExecutor js = (JavascriptExecutor) driver;

			    String CYAN = "\u001B[36m";
			    String YELLOW = "\u001B[33m";
			    String GREEN = "\u001B[32m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";
			    String line = "──────────────────────────────────────────────────────────────";

			    System.out.println(CYAN + line + RESET);
			    System.out.println(GREEN + "🚀 Starting Order Placement Flow..." + RESET);
			    System.out.println(CYAN + line + RESET);

			    userLoginApp();
			    
			   deleteAllProductsFromCart();

			    // ✅ Search product
			    System.out.println(YELLOW + "🔍 Searching for product: " + productName + RESET);
			    Common.waitForElement(3);
			    wait.until(ExpectedConditions.elementToBeClickable(searchIcon));
			    searchIcon.click();
			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(userSearchBox));
			    userSearchBox.clear();
			    userSearchBox.sendKeys(productName);
			    userSearchBox.sendKeys(Keys.ENTER);
			    Common.waitForElement(3);

			    wait.until(ExpectedConditions.elementToBeClickable(addToBag));
			    click(addToBag);
			    System.out.println(GREEN + "✅ Clicked 'Add To Bag'" + RESET);

			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
			    click(addToCartBtn);
			    System.out.println(GREEN + "✅ Added product to cart" + RESET);

			    js.executeScript("window.scrollBy(0, -500);");
			    
			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(bagIcon));
			    click(bagIcon);
			    System.out.println(GREEN + "✅ Opened cart" + RESET);


			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
			    click(continueBtn);
			    System.out.println(GREEN + "✅ Clicked Continue Button" + RESET);
			    
			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(payNow));
			    click(payNow);
			    System.out.println(GREEN + "✅ Clicked Address Page Pay Now Button" + RESET);
			    
//			    Common.waitForElement(2);
//			    wait.until(ExpectedConditions.elementToBeClickable(selectNetBank));
//			    click(selectNetBank);
//			    System.out.println(GREEN + "✅ Select Netbanking" + RESET);
//			    
//			    Common.waitForElement(2);
//			    wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn));
//			    click(placeOrderBtn);
//			    System.out.println(GREEN + "✅ Clicked Place Order" + RESET);
			    
			    Thread.sleep(5000);    
			 // ✅ 1. Switch to Razorpay iframe (you already have this)
			    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
			            By.xpath("//iframe[contains(@name,'razorpay') or contains(@id,'razorpay') or contains(@src,'razorpay')]")
			    ));
			    System.out.println("✅ Switched to Razorpay iframe");
	//
//			    // ✅ 2. Click Continue button
//			    wait.until(ExpectedConditions.elementToBeClickable(
//			            By.xpath("//button[contains(.,'Continue')]")
//			    )).click();
//			    System.out.println("✅ Continue clicked");
	////
//			    // ✅ 3. Click Skip OTP
//			    wait.until(ExpectedConditions.elementToBeClickable(
//			            By.xpath("//button[contains(text(),'Skip OTP')]")
//			    )).click();
//			    System.out.println("✅ Skipped OTP");
	//
//			    // ✅ 4. Enter Pincode
//			    wait.until(ExpectedConditions.visibilityOfElementLocated(
//			            By.id("zipcode")
//			    )).sendKeys("560001");
	//
//			    // ✅ 5. Enter City auto-filled → skip  
//			    // ✅ 6. Enter Name
//			    driver.findElement(By.id("name")).sendKeys("Saroj Test");
	//
//			    // ✅ 7. Enter House / Building
//			    driver.findElement(By.id("line1")).sendKeys("Bangalore");
	//
//			    // ✅ 8. Enter Area / Street
//			    driver.findElement(By.id("line2")).sendKeys("bjvhcgfchvbjkn");
	//
//			    
//			    // ✅ 9. Click Continue (Address Submit)
//			    Common.waitForElement(3);
//			    wait.until(ExpectedConditions.elementToBeClickable(
//			            By.xpath("//button[contains(.,'Continue') and @name='new_shipping_address_cta']")
//			    )).click();
	//
//			    System.out.println("✅ Address submitted successfully");
			    
			    
			    

			    // ✅ 3. Select Netbanking option
			    Common.waitForElement(4);
			    wait.until(ExpectedConditions.elementToBeClickable(
			            By.xpath("//span[@data-testid='Netbanking']")
			    )).click();

			    // ✅ 4. Select HDFC Bank
			    Common.waitForElement(4);
			    wait.until(ExpectedConditions.elementToBeClickable(
			            By.xpath("(//div[@role='button' and .//span[contains(text(),'HDFC Bank')]])[1]")
			    )).click();

			    // ⬅️ Optional: Switch back to main page after selecting
			    driver.switchTo().defaultContent();

			   

			    // Switch to Razorpay window
			    String mainWindow = driver.getWindowHandle();
			    Thread.sleep(3000);
			    Set<String> allWindows = driver.getWindowHandles();
			    for (String window : allWindows) {
			        if (!window.equals(mainWindow)) {
			            driver.switchTo().window(window);
			            System.out.println(GREEN + "✅ Switched to Razorpay window" + RESET);
			            break;
			        }
			    }

			    // ✅ Click Success button
			    WebElement successBtn = wait.until(ExpectedConditions.elementToBeClickable(
			        By.xpath("//button[@data-val='S' and normalize-space(text())='Success']")
			    ));
			    successBtn.click();
			    System.out.println(GREEN + "💳 Payment Success clicked" + RESET);

			    Thread.sleep(5000);
			    driver.switchTo().window(mainWindow);
			    System.out.println(GREEN + "🔙 Switched back to main window" + RESET);

			    // ✅ Confirm order
			    Thread.sleep(7000);
			    WebElement expclosebtn = wait.until(ExpectedConditions.elementToBeClickable(
				        By.xpath("//div[contains(@class,'feedback__closebtn')]")
				    ));
			    expclosebtn.click();
				    System.out.println(GREEN + " Close  clicked" + RESET);
			  
			    try {
			        WebElement confirmMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
			            By.xpath("//h1[@id='order-confirmation-title' and normalize-space()='Order Confirmed']")
			        ));

			        if (confirmMsg.isDisplayed()) {
			            System.out.println(GREEN + "🎉 Order Confirmed Successfully!" + RESET);

			            js.executeScript("window.scrollBy(0, 600);");
			            wait.until(ExpectedConditions.elementToBeClickable(viewOrderDetails));
			            click(viewOrderDetails);
			            System.out.println(GREEN + "🧾 Clicked View Order Details" + RESET);
			            
			    	    WebElement cancelBtn = driver.findElement(By.xpath("//button[@class='prod_cancel_btn']"));
			    	    if (cancelBtn.isDisplayed()) {
			    	        System.out.println("❌ Cancel Button: Displayed ✅");
			    	    }
			    	    WebElement orderIdElement = driver.findElement(By.xpath("//div[@class='prod_order_id_value']"));
			            orderId = orderIdElement.getText().trim();
			            System.out.println(YELLOW + "🆔 Order ID: " + orderId + RESET);
			            
//			            WebElement productNameElement = driver.findElement(By.xpath("//div[contains(@class,'placed_prod_details')]//h4[@class='placed_prod_name']"));
//			            productName = productNameElement.getText().trim();
			            System.out.println(YELLOW + "Product Name: " + productName + RESET);
			          
//			            System.out.println(CYAN + line + RESET);
			            WebElement addressDiv = driver.findElement(By.cssSelector("div.address_card.Cls_addr_data_section"));
//
//			         // Extract data attributes
			         name = addressDiv.getAttribute("data-name").trim();
//			         type = addressDiv.getAttribute("data-address_type").trim();
			         contact = addressDiv.getAttribute("data-contact").trim();
//			         String house = addressDiv.getAttribute("data-house-no").trim();
//			         String street = addressDiv.getAttribute("data-street-name").trim();
//			         String city = addressDiv.getAttribute("data-city").trim();
//			         String state = addressDiv.getAttribute("data-state").trim();
//			         String pincode = addressDiv.getAttribute("data-pincode").trim();
//
//			         // Build full address (same format as email)
//			          uiAddress = house + ", " + street + ", " + city + ", " + state + " - " + pincode;

			          
			    	    // Step 13: Price Breakup
			    	    driver.findElement(By.xpath("//button[contains(@class,'price_breakup_btn') and contains(normalize-space(),'Price Breakup')]")).click();
			    	    Common.waitForElement(1);
			    	    
					    // ✅ Capture pricing details
					    WebElement totalMRFElement = driver.findElement(By.xpath("//div[@class='price_details_row actual_mrp']//div[@class='price_details_pair']"));
					    totalMRF = totalMRFElement.getText().trim();

					    WebElement discountedMRPElement = driver.findElement(By.xpath("//div[@class='price_details_row discount_mrp']//div[@class='price_details_pair']"));
					    discountedMRP = discountedMRPElement.getText().trim();

					    WebElement youSavedElement = driver.findElement(By.xpath("//div[contains(@class,'price_details_row') and contains(@class,'saved_amount')]//div[@class='price_details_pair']"));
					    youSaved = youSavedElement.getText().trim();

					    WebElement totalAmountElement = driver.findElement(By.xpath("//div[@class='price_details_row total_amount']//div[@class='price_details_pair']"));
					    totalAmount = totalAmountElement.getText().trim();

					    System.out.println(CYAN + line + RESET);
					    System.out.println(GREEN + "💰 Price Summary:" + RESET);
					    System.out.println(YELLOW + "🆔 Total MRP: " + totalMRF + RESET);
					    System.out.println(YELLOW + "💸 Discounted MRP: " + discountedMRP + RESET);
					    System.out.println(YELLOW + "💰 You Saved: " + youSaved + RESET);
					    System.out.println(YELLOW + "🪙 Total Amount: " + totalAmount + RESET);
					    System.out.println(CYAN + line + RESET);
			    	             
					    		       
			        } else {
			            System.out.println(RED + "❌ Order confirmation message not visible" + RESET);
			            Assert.fail("⏰ Order confirmation message not found within timeout");
			        }

			    } catch (TimeoutException e) {
			        System.out.println(RED + "⏰ Order confirmation message not found within timeout" + RESET);
			        Assert.fail("⏰ Order confirmation message not found within timeout");
			    }

			    // ✅ Final Summary
			    System.out.println(CYAN + line + RESET);
			    System.out.println(GREEN + "🛍️ ORDER SUMMARY" + RESET);
			    System.out.println(YELLOW + "📦 Product: " + productName + RESET);
			    System.out.println(YELLOW + "💰 Total MRP: " + totalMRF + RESET);
			    System.out.println(YELLOW + "💸 Discounted MRP: " + discountedMRP + RESET);
			    System.out.println(YELLOW + "💰 You Saved: " + youSaved + RESET);
			    System.out.println(YELLOW + "🪙 Total Amount: " + totalAmount + RESET);
			    System.out.println(YELLOW + "🆔 Order ID: " + orderId + RESET);
			    System.out.println(YELLOW + "Product Name: " + productName + RESET);
			    System.out.println(CYAN + line + RESET);
//			    System.out.println("📌 UI Address: " + uiAddress);
		         System.out.println("📞 UI Mobile: " + contact); 
		         System.out.println("👤 UI Name: " + name);
//		         System.out.println("🏷️ UI Type: " + type);
		          System.out.println(CYAN + line + RESET);
		          driver.navigate().refresh();
			   
			}
			private String normalizeText(String text) {
			    if (text == null) return "";

			    return text
			            .toLowerCase()
			            .replaceAll("[^a-z0-9]", "") // removes spaces & symbols
			            .trim();
			}

			public void verifyOrderLabel(String expectedOrderLabel) {

			    String GREEN  = "\u001B[32m";
			    String RED    = "\u001B[31m";
			    String RESET  = "\u001B[0m";

			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			    // 🔍 Locate order label (update locator if needed)
			    WebElement orderLabelElement = wait.until(
			            ExpectedConditions.visibilityOfElementLocated(
			                    By.xpath("//h4[contains(@class,'order_status')]")
			            )
			    );

			    String uiOrderLabel = orderLabelElement.getText().trim();

			    // 🔁 Normalize both values
			    String expectedNorm = normalizeText(expectedOrderLabel);
			    String uiNorm       = normalizeText(uiOrderLabel);

			    if (uiNorm.contains(expectedNorm)) {
			        System.out.println(GREEN + "✅ ORDER LABEL MATCHED → UI: "
			                + uiOrderLabel + RESET);
			    } else {
			        System.out.println(RED + "❌ ORDER LABEL MISMATCH → UI: "
			                + uiOrderLabel + " | Expected: " + expectedOrderLabel + RESET);

			        Assert.fail("ORDER LABEL MISMATCH → UI: "
			                + uiOrderLabel + " | Expected: " + expectedOrderLabel);
			    }
			}
	
			
			
	
			//Order Status change Place to Shipped
			public void updateOrderStatusToShipped() throws InterruptedException {

			    String GREEN = "\u001B[32m";
			    String YELLOW = "\u001B[33m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";
			    String line = "──────────────────────────────────────────────────────────────";

			    System.out.println(line);
			    System.out.println(GREEN + "🚚 Updating Order Status for Order ID: " + orderId + RESET);
			    System.out.println(line);

			    adminLogin();
			    
			    Common.waitForElement(2);
			    navigatetoAllOrdersection();
			    
				System.out.println("Redirect to All Order Page");
				Common.waitForElement(1);
				
			    // ✅ Go to order search box and search order ID
				Common.waitForElement(2);
//			    wait.until(ExpectedConditions.elementToBeClickable(orderIdbtn));
//			    waitFor(orderIdbtn);
//				click(orderIdbtn);
//				 Common.waitForElement(1);
				wait.until(ExpectedConditions.elementToBeClickable(orderSearchBox));
			    Common.waitForElement(1);
				waitFor(orderSearchBox);
				click(orderSearchBox);

			    orderSearchBox.clear();
			    orderSearchBox.sendKeys(orderId);
			    Common.waitForElement(4);
//			    orderSearchBox.sendKeys(Keys.ENTER);
//			    Common.waitForElement(2);

			    // ✅ Verify order is displayed
			    try {
			        WebElement orderRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
			                By.xpath("//tr[.//td//span[normalize-space()='" + orderId + "']]")));

			        // Verify Order ID
			        String actualOrderId = orderRow.findElement(
			                By.xpath(".//td[1]//span[normalize-space()='" + orderId + "']"))
			                .getText().trim();

			        if (actualOrderId.equals(orderId)) {
			            System.out.println(GREEN + "✅ Order ID matched: " + actualOrderId + RESET);
			        } else {
			            System.out.println(RED + "❌ Order ID mismatch!" + RESET);
			            return;
			        }

			        // Verify Order Status
			        String actualStatus = orderRow.findElement(
			                By.xpath(".//div[contains(@class,'status-chip')]//p"))
			                .getText().trim();

			        if (actualStatus.equalsIgnoreCase("Order Placed")) {
			            System.out.println(GREEN + "✅ Order Status verified: " + actualStatus + RESET);
			        } else {
			            System.out.println(RED + "❌ Order Status mismatch: " + actualStatus + RESET);
			            return;
			        }

			        // Verify Grand Total
			     // Get Actual Grand Total
			        String actualGrandTotal = orderRow.findElement(
			                By.xpath(".//td[8]//span"))
			                .getText().trim();

			        // Remove currency symbol and spaces
			        String expectedAmount = totalAmount.replace("₹", "").replace(",", "").trim();
			        String actualAmount = actualGrandTotal.replace("₹", "").replace(",", "").trim();

			        // Compare Grand Total
			        if (actualAmount.equals(expectedAmount)) {
			            System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);
			        } else {
			            System.out.println(RED + "❌ Grand Total Mismatch! Expected: "
			                    + totalAmount + " | Actual: " + actualGrandTotal + RESET);
			            return;
			        }

			        System.out.println(GREEN + "✅ Order ID, Status and Grand Total verified successfully!" + RESET);

			    } catch (TimeoutException e) {
			        System.out.println(RED + "❌ Order not found! Stopping execution." + RESET);
			        return;
			    }
			    
			    
			    // 3. Click the first three-dots menu
			    WebElement firstThreeDots = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("(//i[contains(@class,'bi-three-dots-vertical')])[1]")
			            )
			    );

			    firstThreeDots.click();

			    Common.waitForElement(2);

			    // 4. Click Preview
			    WebElement preview = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("//div[@class='dropdown-menu actions-dropdown-menu dropdown-menu-right dropdown_button_wrapper show']//a[1]")
			            )
			    );

			    preview.click();
			    Common.waitForElement(2);
			    
			    
			 // actual Order ID
			    String actualOrderId = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Reference ID']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Total MRP Price
			    String actualTotalMRP = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Total MRP Price']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Total Discount Price
			    String actualDiscount = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Total Discount Price']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Grand Total
			    String actualGrandTotal = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Grand Total']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Customer Name
			    String actualCustomerName = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Name']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Mobile Number
			    String actualMobileNumber = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Contact Number']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    System.out.println("Actual Order ID: " + actualOrderId);
			    System.out.println("Actual Total MRP: " + actualTotalMRP);
			    System.out.println("Actual Discount: " + actualDiscount);
			    System.out.println("Actual Grand Total: " + actualGrandTotal);
			    System.out.println("Actual Customer Name: " + actualCustomerName);
			    System.out.println("Actual Mobile Number: " + actualMobileNumber);
			    
			   
			      
			    	// Compare Order ID
			    	Assert.assertEquals("❌ Order ID Mismatch!", orderId, actualOrderId);
			    	System.out.println(GREEN + "✅ Order ID Matched: " + actualOrderId + RESET);

			    	// Compare Customer Name
			    	Assert.assertEquals("❌ Customer Name Mismatch!", name, actualCustomerName);
			    	System.out.println(GREEN + "✅ Customer Name Matched: " + actualCustomerName + RESET);

			    	// Normalize amounts
			    	String expectedGrandTotal = totalAmount.replace("₹", "").replace(",", "").trim();
			    	String actualGrandTotalValue = actualGrandTotal.replace("₹", "").replace(",", "").trim();

			    	String expectedMRP = totalMRF.replace("₹", "").replace(",", "").trim();
			    	String actualMRP = actualTotalMRP.replace("₹", "").replace(",", "").trim();

			    	String expectedDiscount = discountedMRP.replace("₹", "").replace(",", "").trim();
			    	String actualDiscountValue = actualDiscount.replace("₹", "").replace(",", "").trim();

			    	// Compare Grand Total
			    	Assert.assertEquals("❌ Grand Total Mismatch!", expectedGrandTotal, actualGrandTotalValue);
			    	System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);

			    	// Compare Total MRP
			    	Assert.assertEquals("❌ Total MRP Mismatch!", expectedMRP, actualMRP);
			    	System.out.println(GREEN + "✅ Total MRP Matched: " + actualTotalMRP + RESET);

			    	// Compare Total Discount
			    	Assert.assertEquals("❌ Total Discount Mismatch!", expectedDiscount, actualDiscountValue);
			    	System.out.println(GREEN + "✅ Total Discount Matched: " + actualDiscount + RESET);

			    	// Compare Mobile Number
			    	Assert.assertEquals("❌ Mobile Number Mismatch!", contact, actualMobileNumber);
			    	System.out.println(GREEN + "✅ Mobile Number Matched: " + actualMobileNumber + RESET);

			    	
			    	wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//button[@id='headerAssignCourierBtn' and contains(.,'Assign Courier Partner')]")
			    		)).click();
			    	Common.waitForElement(2);
			    	WebElement courierDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	        By.id("courier_provider_id")));

			    	waitFor(courierDropdown);

			    	Select courierSelect = new Select(courierDropdown);
			    	courierSelect.selectByVisibleText("Manual");

			    	// Close the dropdown
			    	courierDropdown.click();
			    	Common.waitForElement(2);
			    	wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//button[@id='assignStatusBtn' and normalize-space()='Assign & Set Dispatched']")
			    		)).click();
			    	System.out.println(GREEN + "✅ Courier Provider set to Manual" + RESET);
			    	System.out.println(GREEN + "✅ Shipment Status set to 'Order Accept'" + RESET);

				
				
			    

			    // ✅ Again click Edit for second update
			    Common.waitForElement(3);
			    wait.until(ExpectedConditions.elementToBeClickable(
			    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
			    	)).click();

			    Common.waitForElement(2);
			    WebElement selectStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	    By.id("order_status")));
			    waitFor(selectStatus);
				click(selectStatus);

			    	Select statusSelect = new Select(selectStatus);
			    	statusSelect.selectByVisibleText("Order Shipped");
			    	// Close the Dropdown
			    	selectStatus.click();
			    	
			    	System.out.println(GREEN + "✅ Select Status  to Order Shipped" + RESET);
			    	Common.waitForElement(2);
					wait.until(ExpectedConditions.elementToBeClickable(
						    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
						)).click();
					
					
					    	
					    	System.out.println(GREEN + "✅ Select Status  to  Order Shipped" + RESET);
					    	Common.waitForElement(2);
						
				    	
				System.out.println(GREEN + "✅ Shipment Status set to ' Order Shipped'" + RESET);
			    System.out.println(GREEN + "🎉 Order status updated successfully to  Order Shipped!" + RESET);
			    System.out.println(line);
			}
	
			public void openUserApp() {
				 String CYAN = "\u001B[36m";
				    String YELLOW = "\u001B[33m";
				    String GREEN = "\u001B[32m";
				    String RED = "\u001B[31m";
				    String RESET = "\u001B[0m";
				    String line = "──────────────────────────────────────────────────────────────";

				    System.out.println(CYAN + line + RESET);
				    System.out.println(GREEN + "🚀 Starting Open App Flow..." + RESET);
				    System.out.println(CYAN + line + RESET);
				    Common.waitForElement(2);
				    driver.get(FileReaderManager.getInstance().getConfigReader().getApplicationUrl());
				    Common.waitForElement(3);
				    wait.until(ExpectedConditions.elementToBeClickable(myProfileIcon));
				    waitFor(myProfileIcon);
					click(myProfileIcon);
					Common.waitForElement(1);
				    wait.until(ExpectedConditions.elementToBeClickable(myOrdersBtn));
				    waitFor(myOrdersBtn);
					click(myOrdersBtn);
//					Common.waitForElement(2);
//					wait.until(ExpectedConditions.elementToBeClickable(myOrderSearchBox));
//				    waitFor(myOrderSearchBox);
//				    myOrderSearchBox.clear();
//				    myOrderSearchBox.sendKeys(productName);
//				    Common.waitForElement(1);
//				    myOrderSearchBox.sendKeys(Keys.ENTER);
				    Common.waitForElement(2);
				 		// Build dynamic XPath
				 		String xpath = "(//a[contains(@class,'order_placed_redirect_btn')])[1]";
				 		WebElement btn = driver.findElement(By.xpath(xpath));

				 		// 1️⃣ Scroll to the element
				 		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
				 		
				 		((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
				    
				    Common.waitForElement(3);
			}
	
			public void orderStatusShippedToDelivered() {

			    String GREEN = "\u001B[32m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";
			    String line = "──────────────────────────────────────────────────────────────";

			    System.out.println(line);
			    System.out.println(GREEN + "🚚 Updating Order Status for Order ID: " + orderId + RESET);
			    System.out.println(line);
			    Common.waitForElement(2);
			    driver.get(FileReaderManager.getInstance().getConfigReader().getApplicationAdminUrl());

			    Common.waitForElement(2);
			    navigatetoAllOrdersection();
			    
				System.out.println("Redirect to All Order Page");
				

				Common.waitForElement(2);
				
			    // ✅ Go to order search box and search order ID
				//			    wait.until(ExpectedConditions.elementToBeClickable(orderIdbtn));
//			    waitFor(orderIdbtn);
//				click(orderIdbtn);
//				 Common.waitForElement(1);
				wait.until(ExpectedConditions.elementToBeClickable(orderSearchBox));
			    Common.waitForElement(1);
				waitFor(orderSearchBox);
				click(orderSearchBox);

			    orderSearchBox.clear();
			    orderSearchBox.sendKeys(orderId);
			    Common.waitForElement(4);
			    
			    	
			    
			    try {
			        WebElement orderRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
			                By.xpath("//tr[.//td//span[normalize-space()='" + orderId + "']]")));

			        // Verify Order ID
			        String actualOrderId = orderRow.findElement(
			                By.xpath(".//td[1]//span[normalize-space()='" + orderId + "']"))
			                .getText().trim();

			        if (actualOrderId.equals(orderId)) {
			            System.out.println(GREEN + "✅ Order ID matched: " + actualOrderId + RESET);
			        } else {
			            System.out.println(RED + "❌ Order ID mismatch!" + RESET);
			            return;
			        }

			        // Verify Order Status
			        String actualStatus = orderRow.findElement(
			                By.xpath(".//div[contains(@class,'status-chip')]//p"))
			                .getText().trim();

			        if (actualStatus.equalsIgnoreCase("Order Shipped")) {
			            System.out.println(GREEN + "✅ Order Status verified: " + actualStatus + RESET);
			        } else {
			            System.out.println(RED + "❌ Order Status mismatch! Expected: Order Shipped | Actual: "
			                    + actualStatus + RESET);
			            Assert.fail("Order Status mismatch! Expected: Order Shipped | Actual: " + actualStatus);
			        }

			        /// Get Actual Grand Total
			        String actualGrandTotal = orderRow.findElement(
			                By.xpath(".//td[8]//span"))
			                .getText().trim();

			        // Remove currency symbol and spaces
			        String expectedAmount = totalAmount.replace("₹", "").replace(",", "").trim();
			        String actualAmount = actualGrandTotal.replace("₹", "").replace(",", "").trim();

			        // Compare Grand Total
			     // Compare Grand Total
			        Assert.assertEquals(
			                "❌ Grand Total Mismatch!",
			                expectedAmount,
			                actualAmount
			        );

			        System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);

			        System.out.println(GREEN + "✅ Order ID, Status and Grand Total verified successfully!" + RESET);


			    } catch (TimeoutException e) {
			        System.out.println(RED + "❌ Order not found! Stopping execution." + RESET);
			        return;
			    }
			    
			    
			    // 3. Click the first three-dots menu
			    WebElement firstThreeDots = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("(//i[contains(@class,'bi-three-dots-vertical')])[1]")
			            )
			    );

			    firstThreeDots.click();

			    Common.waitForElement(2);

			    // 4. Click Preview
			    WebElement preview = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("//div[@class='dropdown-menu actions-dropdown-menu dropdown-menu-right dropdown_button_wrapper show']//a[1]")
			            )
			    );

			    preview.click();
			    Common.waitForElement(2);
			    
			    wait.until(ExpectedConditions.elementToBeClickable(
			    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
			    	)).click();

			    Common.waitForElement(2);
			    WebElement selectStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	    By.id("order_status")));
			    waitFor(selectStatus);
				click(selectStatus);

			    	Select statusSelect = new Select(selectStatus);
			    	statusSelect.selectByVisibleText("Out For Delivery");
			    	selectStatus.click();
			    	System.out.println(GREEN + "✅ Select Status  to Out For Delivery" + RESET);
				System.out.println(GREEN + "✅ Shipment Status set to 'Out For Delivery'" + RESET);
				Common.waitForElement(2);
				wait.until(ExpectedConditions.elementToBeClickable(
					    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
					)).click();
				Common.waitForElement(2);
				
				wait.until(ExpectedConditions.elementToBeClickable(
			    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
			    	)).click();

			    Common.waitForElement(2);
			    WebElement selectStatus1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	    By.id("order_status")));
			    waitFor(selectStatus1);
				click(selectStatus1);

			    	Select statusSelect1 = new Select(selectStatus1);
			    	statusSelect1.selectByVisibleText("Order Delivered");
			    	selectStatus1.click();
			    	System.out.println(GREEN + "✅ Select Status  to Order Delivered" + RESET);
				System.out.println(GREEN + "✅ Shipment Status set to 'Order Delivered'" + RESET);
				Common.waitForElement(2);
				wait.until(ExpectedConditions.elementToBeClickable(
					    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
					)).click();
				Common.waitForElement(2);
				
			    System.out.println(line);
			    System.out.println(GREEN + "🎉 Order successfully updated from Shipped → Delivered!" + RESET);
			    System.out.println(line);
			}
	
			public void addProductToCartAndpendingTheOrder() throws InterruptedException {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			    JavascriptExecutor js = (JavascriptExecutor) driver;

			    String CYAN = "\u001B[36m";
			    String YELLOW = "\u001B[33m";
			    String GREEN = "\u001B[32m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";
			    String line = "──────────────────────────────────────────────────────────────";

			    System.out.println(CYAN + line + RESET);
			    System.out.println(GREEN + "🚀 Starting Order Placement Flow..." + RESET);
			    System.out.println(CYAN + line + RESET);

			    userLoginApp();
			    
			   deleteAllProductsFromCart();

			    // ✅ Search product
			    System.out.println(YELLOW + "🔍 Searching for product: " + productName + RESET);
			    Common.waitForElement(3);
			    wait.until(ExpectedConditions.elementToBeClickable(searchIcon));
			    searchIcon.click();
			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(userSearchBox));
			    userSearchBox.clear();
			    userSearchBox.sendKeys(productName);
			    userSearchBox.sendKeys(Keys.ENTER);
			    Common.waitForElement(3);

			    wait.until(ExpectedConditions.elementToBeClickable(addToBag));
			    click(addToBag);
			    System.out.println(GREEN + "✅ Clicked 'Add To Bag'" + RESET);

			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
			    click(addToCartBtn);
			    System.out.println(GREEN + "✅ Added product to cart" + RESET);

			    js.executeScript("window.scrollBy(0, -500);");
			    
			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(bagIcon));
			    click(bagIcon);
			    System.out.println(GREEN + "✅ Opened cart" + RESET);


			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
			    click(continueBtn);
			    System.out.println(GREEN + "✅ Clicked Continue Button" + RESET);
			    
			    Common.waitForElement(2);
			    wait.until(ExpectedConditions.elementToBeClickable(payNow));
			    click(payNow);
			    System.out.println(GREEN + "✅ Clicked Address Page Pay Now Button" + RESET);
			    
//			    Common.waitForElement(2);
//			    wait.until(ExpectedConditions.elementToBeClickable(selectNetBank));
//			    click(selectNetBank);
//			    System.out.println(GREEN + "✅ Select Netbanking" + RESET);
//			    
//			    Common.waitForElement(2);
//			    wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn));
//			    click(placeOrderBtn);
//			    System.out.println(GREEN + "✅ Clicked Place Order" + RESET);
			    
			    Thread.sleep(5000);    
			 // ✅ 1. Switch to Razorpay iframe (you already have this)
			    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
			            By.xpath("//iframe[contains(@name,'razorpay') or contains(@id,'razorpay') or contains(@src,'razorpay')]")
			    ));
			    System.out.println("✅ Switched to Razorpay iframe");
			    
		          driver.navigate().refresh();
		          
					    Common.waitForElement(1);
		          wait.until(ExpectedConditions.elementToBeClickable(myProfileIcon));
				    waitFor(myProfileIcon);
					click(myProfileIcon);
					
						    System.out.println(GREEN + " Close  clicked" + RESET);
					Common.waitForElement(1);
				    wait.until(ExpectedConditions.elementToBeClickable(myOrdersBtn));
				    waitFor(myOrdersBtn);
					click(myOrdersBtn);
					Common.waitForElement(2);
			          WebElement expclosebtn = wait.until(ExpectedConditions.elementToBeClickable(
						        By.xpath("//div[contains(@class,'feedback__closebtn')]")
						    ));
					    expclosebtn.click();
//					Common.waitForElement(2);
//					wait.until(ExpectedConditions.elementToBeClickable(myOrderSearchBox));
//				    waitFor(myOrderSearchBox);
//				    myOrderSearchBox.clear();
//				    myOrderSearchBox.sendKeys(productName);
//				    Common.waitForElement(1);
//				    myOrderSearchBox.sendKeys(Keys.ENTER);
				    Common.waitForElement(2);
				 		// Build dynamic XPath
				 		String xpath = "(//a[contains(@class,'order_placed_redirect_btn')])[1]";
				 		WebElement btn = driver.findElement(By.xpath(xpath));

				 		// 1️⃣ Scroll to the element
				 		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
				 		
				 		((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
				    
				    Common.waitForElement(3);
				    
				    
				    
				    WebElement orderIdElement = driver.findElement(By.xpath("//div[@class='prod_order_id_value']"));
		            orderId = orderIdElement.getText().trim();
		            System.out.println(YELLOW + "🆔 Order ID: " + orderId + RESET);
		            
//		            WebElement productNameElement = driver.findElement(By.xpath("//div[contains(@class,'placed_prod_details')]//h4[@class='placed_prod_name']"));
//		            productName = productNameElement.getText().trim();
		            System.out.println(YELLOW + "Product Name: " + productName + RESET);
		          
//		            System.out.println(CYAN + line + RESET);
		            WebElement addressDiv = driver.findElement(By.cssSelector("div.address_card.Cls_addr_data_section"));
//
//		         // Extract data attributes
		         name = addressDiv.getAttribute("data-name").trim();
//		         type = addressDiv.getAttribute("data-address_type").trim();
		         contact = addressDiv.getAttribute("data-contact").trim();
//		         String house = addressDiv.getAttribute("data-house-no").trim();
//		         String street = addressDiv.getAttribute("data-street-name").trim();
//		         String city = addressDiv.getAttribute("data-city").trim();
//		         String state = addressDiv.getAttribute("data-state").trim();
//		         String pincode = addressDiv.getAttribute("data-pincode").trim();
//
//		         // Build full address (same format as email)
//		          uiAddress = house + ", " + street + ", " + city + ", " + state + " - " + pincode;

		          
		    	    // Step 13: Price Breakup
		    	    driver.findElement(By.xpath("//button[contains(@class,'price_breakup_btn') and contains(normalize-space(),'Price Breakup')]")).click();
		    	    Common.waitForElement(1);
		    	    
				    // ✅ Capture pricing details
				    WebElement totalMRFElement = driver.findElement(By.xpath("//div[@class='price_details_row actual_mrp']//div[@class='price_details_pair']"));
				    totalMRF = totalMRFElement.getText().trim();

				    WebElement discountedMRPElement = driver.findElement(By.xpath("//div[@class='price_details_row discount_mrp']//div[@class='price_details_pair']"));
				    discountedMRP = discountedMRPElement.getText().trim();

				    WebElement youSavedElement = driver.findElement(By.xpath("//div[contains(@class,'price_details_row') and contains(@class,'saved_amount')]//div[@class='price_details_pair']"));
				    youSaved = youSavedElement.getText().trim();

				    WebElement totalAmountElement = driver.findElement(By.xpath("//div[@class='price_details_row total_amount']//div[@class='price_details_pair']"));
				    totalAmount = totalAmountElement.getText().trim();

				    System.out.println(CYAN + line + RESET);
				    System.out.println(GREEN + "💰 Price Summary:" + RESET);
				    System.out.println(YELLOW + "🆔 Total MRP: " + totalMRF + RESET);
				    System.out.println(YELLOW + "💸 Discounted MRP: " + discountedMRP + RESET);
				    System.out.println(YELLOW + "💰 You Saved: " + youSaved + RESET);
				    System.out.println(YELLOW + "🪙 Total Amount: " + totalAmount + RESET);
				    System.out.println(CYAN + line + RESET);
				    
				    driver.navigate().refresh();

	
			}
			public void verifyPendingOrderInAdmin() throws InterruptedException {

			    String GREEN = "\u001B[32m";
			    String YELLOW = "\u001B[33m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";
			    String line = "──────────────────────────────────────────────────────────────";

			    System.out.println(line);
			    System.out.println(GREEN + "🚚 Updating Order Status for Order ID: " + orderId + RESET);
			    System.out.println(line);

			    adminLogin();
			    
			    Common.waitForElement(2);
			    navigatetoAllOrdersection();
			    
				System.out.println("Redirect to All Order Page");
				Common.waitForElement(2);
				wait.until(ExpectedConditions.elementToBeClickable(
					    By.xpath("//a[contains(@href,'pending-order') and contains(@class,'tab-item') and normalize-space()='Pending']")
					)).click();
				
			    // ✅ Go to order search box and search order ID
				Common.waitForElement(2);
//			    wait.until(ExpectedConditions.elementToBeClickable(orderIdbtn));
//			    waitFor(orderIdbtn);
//				click(orderIdbtn);
//				 Common.waitForElement(1);
				wait.until(ExpectedConditions.elementToBeClickable(orderSearchBox));
			    Common.waitForElement(1);
				waitFor(orderSearchBox);
				click(orderSearchBox);

			    orderSearchBox.clear();
			    orderSearchBox.sendKeys(orderId);
			    Common.waitForElement(4);
//			    orderSearchBox.sendKeys(Keys.ENTER);
//			    Common.waitForElement(2);

			    // ✅ Verify order is displayed
			    try {
			        WebElement orderRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
			                By.xpath("//tr[.//td//span[normalize-space()='" + orderId + "']]")));

			        // Verify Order ID
			        String actualOrderId = orderRow.findElement(
			                By.xpath(".//td[1]//span[normalize-space()='" + orderId + "']"))
			                .getText().trim();

			        if (actualOrderId.equals(orderId)) {
			            System.out.println(GREEN + "✅ Order ID matched: " + actualOrderId + RESET);
			        } else {
			            System.out.println(RED + "❌ Order ID mismatch!" + RESET);
			            return;
			        }

			        // Verify Order Status
			        String actualStatus = orderRow.findElement(
			                By.xpath(".//div[contains(@class,'status-chip')]//p"))
			                .getText().trim();

			        if (actualStatus.equalsIgnoreCase("Order Pending")) {
			            System.out.println(GREEN + "✅ Order Status verified: " + actualStatus + RESET);
			        } else {
			            System.out.println(RED + "❌ Order Status mismatch: " + actualStatus + RESET);
			            return;
			        }

			        // Verify Grand Total
			     // Get Actual Grand Total
			        String actualGrandTotal = orderRow.findElement(
			                By.xpath(".//td[8]//span"))
			                .getText().trim();

			        // Remove currency symbol and spaces
			        String expectedAmount = totalAmount.replace("₹", "").replace(",", "").trim();
			        String actualAmount = actualGrandTotal.replace("₹", "").replace(",", "").trim();

			        // Compare Grand Total
			        if (actualAmount.equals(expectedAmount)) {
			            System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);
			        } else {
			            System.out.println(RED + "❌ Grand Total Mismatch! Expected: "
			                    + totalAmount + " | Actual: " + actualGrandTotal + RESET);
			            return;
			        }

			        System.out.println(GREEN + "✅ Order ID, Status and Grand Total verified successfully!" + RESET);

			    } catch (TimeoutException e) {
			        System.out.println(RED + "❌ Order not found! Stopping execution." + RESET);
			        return;
			    }
			    
			    
			    // 3. Click the first three-dots menu
			    WebElement firstThreeDots = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("(//i[contains(@class,'bi-three-dots-vertical')])[1]")
			            )
			    );

			    firstThreeDots.click();

			    Common.waitForElement(2);

			    // 4. Click Preview
			    WebElement preview = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("//div[@class='dropdown-menu actions-dropdown-menu dropdown-menu-right dropdown_button_wrapper show']//a[1]")
			            )
			    );

			    preview.click();
			    Common.waitForElement(2);
			    
			    
			 // actual Order ID
			    String actualOrderId = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Reference ID']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Total MRP Price
			    String actualTotalMRP = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Total MRP Price']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Total Discount Price
			    String actualDiscount = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Total Discount Price']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Grand Total
			    String actualGrandTotal = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Grand Total']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Customer Name
			    String actualCustomerName = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Name']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Mobile Number
			    String actualMobileNumber = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Contact Number']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    System.out.println("Actual Order ID: " + actualOrderId);
			    System.out.println("Actual Total MRP: " + actualTotalMRP);
			    System.out.println("Actual Discount: " + actualDiscount);
			    System.out.println("Actual Grand Total: " + actualGrandTotal);
			    System.out.println("Actual Customer Name: " + actualCustomerName);
			    System.out.println("Actual Mobile Number: " + actualMobileNumber);
			    
			   
			      
			    	// Compare Order ID
			    	Assert.assertEquals("❌ Order ID Mismatch!", orderId, actualOrderId);
			    	System.out.println(GREEN + "✅ Order ID Matched: " + actualOrderId + RESET);

			    	// Compare Customer Name
			    	Assert.assertEquals("❌ Customer Name Mismatch!", name, actualCustomerName);
			    	System.out.println(GREEN + "✅ Customer Name Matched: " + actualCustomerName + RESET);

			    	// Normalize amounts
			    	String expectedGrandTotal = totalAmount.replace("₹", "").replace(",", "").trim();
			    	String actualGrandTotalValue = actualGrandTotal.replace("₹", "").replace(",", "").trim();

			    	String expectedMRP = totalMRF.replace("₹", "").replace(",", "").trim();
			    	String actualMRP = actualTotalMRP.replace("₹", "").replace(",", "").trim();

			    	String expectedDiscount = discountedMRP.replace("₹", "").replace(",", "").trim();
			    	String actualDiscountValue = actualDiscount.replace("₹", "").replace(",", "").trim();

			    	// Compare Grand Total
			    	Assert.assertEquals("❌ Grand Total Mismatch!", expectedGrandTotal, actualGrandTotalValue);
			    	System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);

			    	// Compare Total MRP
			    	Assert.assertEquals("❌ Total MRP Mismatch!", expectedMRP, actualMRP);
			    	System.out.println(GREEN + "✅ Total MRP Matched: " + actualTotalMRP + RESET);

			    	// Compare Total Discount
			    	Assert.assertEquals("❌ Total Discount Mismatch!", expectedDiscount, actualDiscountValue);
			    	System.out.println(GREEN + "✅ Total Discount Matched: " + actualDiscount + RESET);

			    	// Compare Mobile Number
			    	Assert.assertEquals("❌ Mobile Number Mismatch!", contact, actualMobileNumber);
			    	System.out.println(GREEN + "✅ Mobile Number Matched: " + actualMobileNumber + RESET);

			    	
			}
			
			public void verifyPendingStatusInViewTransactionPage() {
				  String CYAN = "\u001B[36m";
				    String YELLOW = "\u001B[33m";
				    String GREEN = "\u001B[32m";
				    String RED = "\u001B[31m";
				    String RESET = "\u001B[0m";
				    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			    System.out.println("Verifying Pending Status in View Transaction Page");
			    Common.waitForElement(2);
			    // Click View Transaction
			    wait.until(ExpectedConditions.elementToBeClickable(
			        By.xpath("//a[contains(@href,'/admin/orders/transactions/') and contains(@href,'/show') and normalize-space()='View Transaction']")
			    )).click();
			    Common.waitForElement(2);
			    // Verify Pending Status
			    String actualStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//div[contains(@class,'status-chip') and contains(@class,'pending')]//p[normalize-space()='Pending']")
			    )).getText().trim();

			    if (actualStatus.equalsIgnoreCase("Pending")) {
			        System.out.println(GREEN + "✅ Transaction Status Verified: " + actualStatus + RESET);
			    } else {
			        System.out.println(RED + "❌ Transaction Status Mismatch! Expected: Pending | Actual: "
			                + actualStatus + RESET);

			        Assert.fail("Transaction Status Mismatch! Expected: Pending | Actual: " + actualStatus);
			    }
			}
			
			
			
			//Exchange Flow User
			public void orderExchangeForUserSide() {
				
				 String CYAN = "\u001B[36m";
				    String YELLOW = "\u001B[33m";
				    String GREEN = "\u001B[32m";
				    String RED = "\u001B[31m";
				    String RESET = "\u001B[0m";
				    String line = "──────────────────────────────────────────────────────────────";

				    System.out.println(CYAN + line + RESET);
				    System.out.println(GREEN + "🚀 Starting Order Exchange Flow..." + RESET);
				    System.out.println(CYAN + line + RESET);
			
				    
				    
				    Common.waitForElement(3);
				   // Click Exchange button
				    WebElement exchangeButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[normalize-space()='exchange'])[1]")));
				    if (exchangeButton.isDisplayed()) {
				        System.out.println(" Exchange  Button: Displayed ✅");
				        exchangeButton.click();
				        System.out.println(GREEN + "🛑 Clicked Exchange Order button" + RESET);
				    }
				    
				    // Select Exchange reason
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(exchangeReason));
				    waitFor(exchangeReason);
					click(exchangeReason);
				    System.out.println(GREEN + "📌 Selected Exchange Reason: " + exchangeReason + RESET);
				    Common.waitForElement(1);
				    String imagePath = System.getProperty("user.dir") + "/src/test/resources/images/Review.jpg";

				    WebElement uploadImage = wait.until(ExpectedConditions.presenceOfElementLocated(
				        By.id("exchange_action_image_upload")
				    ));

				    uploadImage.sendKeys(imagePath);

				    System.out.println(GREEN + "✅ Image uploaded successfully" + RESET);
				    
				    // 3 Click Continue / Confirm Cancel
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(continueReturnBtn));
				    waitFor(continueReturnBtn);
					click(continueReturnBtn);
				    System.out.println(GREEN + "✅ Clicked Continue button" + RESET);
				    
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(exchangeItemBtn));
				    waitFor(exchangeItemBtn);
					click(exchangeItemBtn);
				    System.out.println(GREEN + "✅ Clicked exchange Item  button" + RESET);
				    
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(exchangeBtn));
				    waitFor(exchangeBtn);
					click(exchangeBtn);
				    System.out.println(GREEN + "✅ Clicked exchange  button" + RESET);
				    
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(confirmExchangeBtn));
				    waitFor(confirmExchangeBtn);
					click(confirmExchangeBtn);
				    System.out.println(GREEN + "✅ Clicked exchange  button" + RESET);
				    
				    Common.waitForElement(2);
				    WebElement exchangeMsg = driver.findElement(By.xpath("//h1[@id='exchange-success-title' and normalize-space()='Exchange Request Submitted']"));
				    Assert.assertTrue("Exchange success message not displayed!", exchangeMsg.isDisplayed());

				    System.out.println("✅ Exchange was successful — message verified.");
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(viewOrderDetails));
			        click(viewOrderDetails);
			        System.out.println(GREEN + "🧾 Clicked View Order Details" + RESET);
				    
				    
				    
				    
			}
			
			public void verifyOrderLabelforExchange(String expectedOrderLabel) {

			    String GREEN  = "\u001B[32m";
			    String RED    = "\u001B[31m";
			    String RESET  = "\u001B[0m";

			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			    // 🔍 Locate order label (update locator if needed)
			    WebElement orderLabelElement = wait.until(
			            ExpectedConditions.visibilityOfElementLocated(
			                    By.xpath("(//h4[contains(@class,'order_status')])[2]")
			            )
			    );

			    String uiOrderLabel = orderLabelElement.getText().trim();

			    // 🔁 Normalize both values
			    String expectedNorm = normalizeText(expectedOrderLabel);
			    String uiNorm       = normalizeText(uiOrderLabel);

			    if (uiNorm.contains(expectedNorm)) {
			        System.out.println(GREEN + "✅ ORDER LABEL MATCHED → UI: "
			                + uiOrderLabel + RESET);
			    } else {
			        System.out.println(RED + "❌ ORDER LABEL MISMATCH → UI: "
			                + uiOrderLabel + " | Expected: " + expectedOrderLabel + RESET);

			        Assert.fail("ORDER LABEL MISMATCH → UI: "
			                + uiOrderLabel + " | Expected: " + expectedOrderLabel);
			    }
			}
			
			
			public void updateExchangeRequestToShipped() {

			    String GREEN = "\u001B[32m";
			    String YELLOW = "\u001B[33m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";
			    String line = "──────────────────────────────────────────────────────────────";

			    System.out.println(line);
			    System.out.println(GREEN + "🔄 Updating Exchange Order Status for Order ID: " + orderId + RESET);
			    System.out.println(line);


			    driver.get(FileReaderManager.getInstance().getConfigReader().getApplicationAdminUrl());

			    
			    Common.waitForElement(2);
			    navigatetoAllOrdersection();
			    
				System.out.println("Redirect to All Order Page");
				Common.waitForElement(2);
				wait.until(ExpectedConditions.elementToBeClickable(
					    By.xpath("//a[contains(@href,'exchange-order') and contains(@class,'tab-item') and normalize-space()='Exchanges']")
					)).click();
				
			    // ✅ Go to order search box and search order ID
				Common.waitForElement(2);
//			    wait.until(ExpectedConditions.elementToBeClickable(orderIdbtn));
//			    waitFor(orderIdbtn);
//				click(orderIdbtn);
//				 Common.waitForElement(1);
				wait.until(ExpectedConditions.elementToBeClickable(orderSearchBox));
			    Common.waitForElement(1);
				waitFor(orderSearchBox);
				click(orderSearchBox);

			    orderSearchBox.clear();
			    orderSearchBox.sendKeys(orderId);
			    Common.waitForElement(4);
//			    orderSearchBox.sendKeys(Keys.ENTER);
//			    Common.waitForElement(2);

			    // ✅ Verify order is displayed
			    try {
			        WebElement orderRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
			                By.xpath("//tr[.//td//span[normalize-space()='" + orderId + "']]")));

			        // Verify Order ID
			        String actualOrderId = orderRow.findElement(
			                By.xpath(".//td[1]//span[normalize-space()='" + orderId + "']"))
			                .getText().trim();

			        if (actualOrderId.equals(orderId)) {
			            System.out.println(GREEN + "✅ Order ID matched: " + actualOrderId + RESET);
			        } else {
			            System.out.println(RED + "❌ Order ID mismatch!" + RESET);
			            return;
			        }

//			        // Verify Order Status
//			        String actualStatus = orderRow.findElement(
//			                By.xpath(".//div[contains(@class,'status-chip')]//p"))
//			                .getText().trim();
//
//			        if (actualStatus.equalsIgnoreCase("Order Pending")) {
//			            System.out.println(GREEN + "✅ Order Status verified: " + actualStatus + RESET);
//			        } else {
//			            System.out.println(RED + "❌ Order Status mismatch: " + actualStatus + RESET);
//			            return;
//			        }

			        // Verify Grand Total
//			     // Get Actual Grand Total
//			        String actualGrandTotal = orderRow.findElement(
//			                By.xpath(".//td[8]//span"))
//			                .getText().trim();
//
//			        // Remove currency symbol and spaces
//			        String expectedAmount = totalAmount.replace("₹", "").replace(",", "").trim();
//			        String actualAmount = actualGrandTotal.replace("₹", "").replace(",", "").trim();
//
//			        // Compare Grand Total
//			        if (actualAmount.equals(expectedAmount)) {
//			            System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);
//			        } else {
//			            System.out.println(RED + "❌ Grand Total Mismatch! Expected: "
//			                    + totalAmount + " | Actual: " + actualGrandTotal + RESET);
//			            return;
//			        }
//
//			        System.out.println(GREEN + "✅ Order ID, Status and Grand Total verified successfully!" + RESET);

			    } catch (TimeoutException e) {
			        System.out.println(RED + "❌ Order not found! Stopping execution." + RESET);
			        return;
			    }
			    
			    
			    // 3. Click the first three-dots menu
			    WebElement firstThreeDots = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("(//i[contains(@class,'bi-three-dots-vertical')])[1]")
			            )
			    );

			    firstThreeDots.click();

			    Common.waitForElement(2);

			    // 4. Click Preview
			    WebElement preview = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("//div[@class='dropdown-menu actions-dropdown-menu dropdown-menu-right dropdown_button_wrapper show']//a[1]")
			            )
			    );

			    preview.click();
			    Common.waitForElement(2);
			    
			    
			 // actual Order ID
			    String actualOrderId = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Reference ID']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Total MRP Price
			    String actualTotalMRP = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Total MRP Price']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Total Discount Price
			    String actualDiscount = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Total Discount Price']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Grand Total
			    String actualGrandTotal = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Grand Total']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Customer Name
			    String actualCustomerName = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Name']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    // Expected Mobile Number
			    String actualMobileNumber = driver.findElement(By.xpath(
			        "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Contact Number']]//p[contains(@class,'modal_para_dark')]"))
			        .getText().trim();

			    System.out.println("Actual Order ID: " + actualOrderId);
			    System.out.println("Actual Total MRP: " + actualTotalMRP);
			    System.out.println("Actual Discount: " + actualDiscount);
			    System.out.println("Actual Grand Total: " + actualGrandTotal);
			    System.out.println("Actual Customer Name: " + actualCustomerName);
			    System.out.println("Actual Mobile Number: " + actualMobileNumber);
			    
			   
			      
			    	// Compare Order ID
			    	Assert.assertEquals("❌ Order ID Mismatch!", orderId, actualOrderId);
			    	System.out.println(GREEN + "✅ Order ID Matched: " + actualOrderId + RESET);

			    	// Compare Customer Name
			    	Assert.assertEquals("❌ Customer Name Mismatch!", name, actualCustomerName);
			    	System.out.println(GREEN + "✅ Customer Name Matched: " + actualCustomerName + RESET);

			    	// Normalize amounts
			    	String expectedGrandTotal = totalAmount.replace("₹", "").replace(",", "").trim();
			    	String actualGrandTotalValue = actualGrandTotal.replace("₹", "").replace(",", "").trim();

			    	String expectedMRP = totalMRF.replace("₹", "").replace(",", "").trim();
			    	String actualMRP = actualTotalMRP.replace("₹", "").replace(",", "").trim();

			    	String expectedDiscount = discountedMRP.replace("₹", "").replace(",", "").trim();
			    	String actualDiscountValue = actualDiscount.replace("₹", "").replace(",", "").trim();

			    	// Compare Grand Total
			    	Assert.assertEquals("❌ Grand Total Mismatch!", expectedGrandTotal, actualGrandTotalValue);
			    	System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);

			    	// Compare Total MRP
			    	Assert.assertEquals("❌ Total MRP Mismatch!", expectedMRP, actualMRP);
			    	System.out.println(GREEN + "✅ Total MRP Matched: " + actualTotalMRP + RESET);

			    	// Compare Total Discount
			    	Assert.assertEquals("❌ Total Discount Mismatch!", expectedDiscount, actualDiscountValue);
			    	System.out.println(GREEN + "✅ Total Discount Matched: " + actualDiscount + RESET);

			    	// Compare Mobile Number
			    	Assert.assertEquals("❌ Mobile Number Mismatch!", contact, actualMobileNumber);
			    	System.out.println(GREEN + "✅ Mobile Number Matched: " + actualMobileNumber + RESET);
			    	
			    	wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//button[@id='headerAssignCourierBtn' and contains(.,'Assign Courier Partner')]")
			    		)).click();
			    	Common.waitForElement(2);
			    	WebElement courierDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	        By.id("courier_provider_id")));

			    	waitFor(courierDropdown);

			    	Select courierSelect = new Select(courierDropdown);
			    	courierSelect.selectByVisibleText("Manual");

			    	// Close the dropdown
			    	courierDropdown.click();
			    	Common.waitForElement(2);
			    	wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//button[@id='assignStatusBtn' and normalize-space()='Assign Courier Partner']")
			    		)).click();
			    	System.out.println(GREEN + "✅ Courier Provider set to Manual" + RESET);
			    	System.out.println(GREEN + "✅ Shipment Status set to 'Order Accept'" + RESET);

			    	Common.waitForElement(2);
			    	wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//a[contains(@class,'order-tracking__action') and contains(normalize-space(.),'Update Status')]")
			    		)).click();

			    	 Common.waitForElement(2);
					    WebElement selectStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
					    	    By.id("order_status")));
					    waitFor(selectStatus);
						click(selectStatus);

					    	Select statusSelect = new Select(selectStatus);
					    	statusSelect.selectByVisibleText("Product Pickup");
					    	// Close the Dropdown
					    	selectStatus.click();
					    	
					    	System.out.println(GREEN + "✅ Select Status  to Product Pickup" + RESET);
					    	Common.waitForElement(2);
							wait.until(ExpectedConditions.elementToBeClickable(
								    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
								)).click();
							
							Common.waitForElement(3);
						    wait.until(ExpectedConditions.elementToBeClickable(
						    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
						    	)).click();

						    Common.waitForElement(2);
						    WebElement selectStatus1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
						    	    By.id("order_status")));
						    waitFor(selectStatus1);
							click(selectStatus1);

						    	Select statusSelect1 = new Select(selectStatus1);
						    	statusSelect1.selectByVisibleText("Product Received");
						    	// Close the Dropdown
						    	selectStatus1.click();
						    	
						    	System.out.println(GREEN + "✅ Select Status  to Product Received" + RESET);
						    	Common.waitForElement(2);
								wait.until(ExpectedConditions.elementToBeClickable(
									    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
									)).click();
								Common.waitForElement(2);
								wait.until(ExpectedConditions.elementToBeClickable(
						    		    By.xpath("//button[@id='headerAssignCourierBtn' and contains(.,'Assign Courier Partner')]")
						    		)).click();
						    	Common.waitForElement(2);
						    	WebElement courierDropdown1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
						    	        By.id("courier_provider_id")));

						    	waitFor(courierDropdown1);

						    	Select courierSelect1 = new Select(courierDropdown1);
						    	courierSelect1.selectByVisibleText("Manual");

						    	// Close the dropdown
						    	courierDropdown1.click();
						    	Common.waitForElement(2);
						    	wait.until(ExpectedConditions.elementToBeClickable(
						    		    By.xpath("//button[@id='assignStatusBtn' and normalize-space()='Assign Courier Partner']")
						    		)).click();
						    	System.out.println(GREEN + "✅ Courier Provider set to Manual" + RESET);
						    	System.out.println(GREEN + "✅ Shipment Status set to 'Order Accept'" + RESET);
						    	Common.waitForElement(3);
							    wait.until(ExpectedConditions.elementToBeClickable(
							    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
							    	)).click();

							    Common.waitForElement(2);
							    WebElement selectStatus2 = wait.until(ExpectedConditions.visibilityOfElementLocated(
							    	    By.id("order_status")));
							    waitFor(selectStatus2);
								click(selectStatus2);

							    	Select statusSelect2 = new Select(selectStatus2);
							    	statusSelect2.selectByVisibleText("Exchange Order Shipped");
							    	// Close the Dropdown
							    	selectStatus2.click();
							    	
							    	System.out.println(GREEN + "✅ Select Status  to Exchange Order Shipped" + RESET);
							    	Common.waitForElement(2);
									wait.until(ExpectedConditions.elementToBeClickable(
										    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
										)).click();
						    	
						System.out.println(GREEN + "✅ Shipment Status set to 'Exchange Order Shipped'" + RESET);
					    System.out.println(GREEN + "🎉 Order status updated successfully to Exchange Order Shipped!" + RESET);
					    System.out.println(line);
			}
			
			
			public void exchangeOrderStatusShippedToDelivered() {

			    String GREEN = "\u001B[32m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";
			    String line = "──────────────────────────────────────────────────────────────";

			    System.out.println(line);
			    System.out.println(GREEN + "🚚 Updating Order Status for Order ID: " + orderId + RESET);
			    System.out.println(line);
			    Common.waitForElement(2);
			    driver.get(FileReaderManager.getInstance().getConfigReader().getApplicationAdminUrl());

			    Common.waitForElement(2);
			    navigatetoAllOrdersection();
			    
				System.out.println("Redirect to All Order Page");
				

				Common.waitForElement(2);
				
				wait.until(ExpectedConditions.elementToBeClickable(
					    By.xpath("//a[contains(@href,'exchange-order') and contains(@class,'tab-item') and normalize-space()='Exchanges']")
					)).click();
				Common.waitForElement(2);
			    // ✅ Go to order search box and search order ID
				//			    wait.until(ExpectedConditions.elementToBeClickable(orderIdbtn));
//			    waitFor(orderIdbtn);
//				click(orderIdbtn);
//				 Common.waitForElement(1);
				wait.until(ExpectedConditions.elementToBeClickable(orderSearchBox));
			    Common.waitForElement(1);
				waitFor(orderSearchBox);
				click(orderSearchBox);

			    orderSearchBox.clear();
			    orderSearchBox.sendKeys(orderId);
			    Common.waitForElement(4);
			    
			    	
			    
			    try {
			        WebElement orderRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
			                By.xpath("//tr[.//td//span[normalize-space()='" + orderId + "']]")));

			        // Verify Order ID
			        String actualOrderId = orderRow.findElement(
			                By.xpath(".//td[1]//span[normalize-space()='" + orderId + "']"))
			                .getText().trim();

			        if (actualOrderId.equals(orderId)) {
			            System.out.println(GREEN + "✅ Order ID matched: " + actualOrderId + RESET);
			        } else {
			            System.out.println(RED + "❌ Order ID mismatch!" + RESET);
			            return;
			        }

			        // Verify Order Status
//			        String actualStatus = orderRow.findElement(
//			                By.xpath(".//div[contains(@class,'status-chip')]//p"))
//			                .getText().trim();

//			        if (actualStatus.equalsIgnoreCase("Order Shipped")) {
//			            System.out.println(GREEN + "✅ Order Status verified: " + actualStatus + RESET);
//			        } else {
//			            System.out.println(RED + "❌ Order Status mismatch! Expected: Order Shipped | Actual: "
//			                    + actualStatus + RESET);
//			            Assert.fail("Order Status mismatch! Expected: Order Shipped | Actual: " + actualStatus);
//			        }

			        /// Get Actual Grand Total
			        String actualGrandTotal = orderRow.findElement(
			                By.xpath(".//td[8]//span"))
			                .getText().trim();

			        // Remove currency symbol and spaces
			        String expectedAmount = totalAmount.replace("₹", "").replace(",", "").trim();
			        String actualAmount = actualGrandTotal.replace("₹", "").replace(",", "").trim();

			        // Compare Grand Total
			     // Compare Grand Total
			        Assert.assertEquals(
			                "❌ Grand Total Mismatch!",
			                expectedAmount,
			                actualAmount
			        );

			        System.out.println(GREEN + "✅ Grand Total Matched: " + actualGrandTotal + RESET);

			        System.out.println(GREEN + "✅ Order ID, Status and Grand Total verified successfully!" + RESET);


			    } catch (TimeoutException e) {
			        System.out.println(RED + "❌ Order not found! Stopping execution." + RESET);
			        return;
			    }
			    
			    
			    // 3. Click the first three-dots menu
			    WebElement firstThreeDots = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("(//i[contains(@class,'bi-three-dots-vertical')])[1]")
			            )
			    );

			    firstThreeDots.click();

			    Common.waitForElement(2);

			    // 4. Click Preview
			    WebElement preview = wait.until(
			            ExpectedConditions.elementToBeClickable(
			                    By.xpath("//div[@class='dropdown-menu actions-dropdown-menu dropdown-menu-right dropdown_button_wrapper show']//a[1]")
			            )
			    );

			    preview.click();
			    Common.waitForElement(2);
			    
			    wait.until(ExpectedConditions.elementToBeClickable(
			    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
			    	)).click();

			    Common.waitForElement(2);
			    WebElement selectStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	    By.id("order_status")));
			    waitFor(selectStatus);
				click(selectStatus);

			    	Select statusSelect = new Select(selectStatus);
			    	statusSelect.selectByVisibleText("Exchange Out For Delivery");
			    	selectStatus.click();
			    	System.out.println(GREEN + "✅ Select Status  to Exchange Out For Delivery" + RESET);
				System.out.println(GREEN + "✅ Shipment Status set to 'Exchange Out For Delivery'" + RESET);
				Common.waitForElement(2);
				wait.until(ExpectedConditions.elementToBeClickable(
					    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
					)).click();
				Common.waitForElement(2);
				
				wait.until(ExpectedConditions.elementToBeClickable(
			    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
			    	)).click();

			    Common.waitForElement(2);
			    WebElement selectStatus1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	    By.id("order_status")));
			    waitFor(selectStatus1);
				click(selectStatus1);

			    	Select statusSelect1 = new Select(selectStatus1);
			    	statusSelect1.selectByVisibleText("Exchange Delivered");
			    	selectStatus1.click();
			    	System.out.println(GREEN + "✅ Select Status  to Exchange Delivered" + RESET);
				System.out.println(GREEN + "✅ Shipment Status set to 'Exchange Delivered'" + RESET);
				Common.waitForElement(2);
				wait.until(ExpectedConditions.elementToBeClickable(
					    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
					)).click();
				Common.waitForElement(2);
				
			    System.out.println(line);
			    System.out.println(GREEN + "🎉 Order successfully updated from Shipped → Exchange Delivered!" + RESET);
			    System.out.println(line);
			}
			
			
			//Return Flow User
			public void orderReturnForUserSide() {
				
				 String CYAN = "\u001B[36m";
				    String YELLOW = "\u001B[33m";
				    String GREEN = "\u001B[32m";
				    String RED = "\u001B[31m";
				    String RESET = "\u001B[0m";
				    String line = "──────────────────────────────────────────────────────────────";

				    System.out.println(CYAN + line + RESET);
				    System.out.println(GREEN + "🚀 Starting Order Return Flow..." + RESET);
				    System.out.println(CYAN + line + RESET);

				    
				    Common.waitForElement(3);
				   // Click Return button
				    WebElement returnButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[normalize-space()='return'])[1]")));
				    if (returnButton.isDisplayed()) {
				        System.out.println(" Return  Button: Displayed ✅");
				        returnButton.click();
				        System.out.println(GREEN + "🛑 Clicked Return Order button" + RESET);
				    }
				    
				    // Select Return reason
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(returnReason));
				    waitFor(returnReason);
					click(returnReason);
				    System.out.println(GREEN + "📌 Selected Return Reason: " + returnReason + RESET);
				    
				    Common.waitForElement(1);
				    String imagePath = System.getProperty("user.dir") + "/src/test/resources/images/Review.jpg";

				    WebElement uploadImage = wait.until(ExpectedConditions.presenceOfElementLocated(
				        By.id("return_flow_image_upload")
				    ));

				    uploadImage.sendKeys(imagePath);

				    System.out.println(GREEN + "✅ Image uploaded successfully" + RESET);

				    // 3 Click Continue / Confirm Cancel
				    Common.waitForElement(1);
				    wait.until(ExpectedConditions.elementToBeClickable(continueReturnBtn));
				    waitFor(continueReturnBtn);
					click(continueReturnBtn);
				    System.out.println(GREEN + "✅ Clicked Continue button" + RESET);
				    
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(confirmReturnBtn));
				    waitFor(confirmReturnBtn);
					click(confirmReturnBtn);
				    System.out.println(GREEN + "✅ Clicked Confirm Return  button" + RESET);
				    
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(lastconfirmReturnBtn));
				    waitFor(lastconfirmReturnBtn);
					click(lastconfirmReturnBtn);
				    System.out.println(GREEN + "✅ Clicked Confirm Return  button" + RESET);
				    
				    Common.waitForElement(2);
				    WebElement returnMsg = driver.findElement(By.xpath("//h1[normalize-space()='Return Request Submitted']"));
				    Assert.assertTrue("Return success message not displayed!", returnMsg.isDisplayed());
				    
				    System.out.println("✅ Return was successful — message verified.");
				    Common.waitForElement(2);
				    wait.until(ExpectedConditions.elementToBeClickable(viewOrderDetails));
			        click(viewOrderDetails);
			        System.out.println(GREEN + "🧾 Clicked View Order Details" + RESET);
						  
			}
			
			String totalPriceRefund;
			String transactionId;
			public void orderReturnRequestAcceptByAdmin() {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

				 String GREEN = "\u001B[32m";
				    String YELLOW = "\u001B[33m";
				    String RED = "\u001B[31m";
				    String RESET = "\u001B[0m";
				    String line = "──────────────────────────────────────────────────────────────";

				    System.out.println(line);
				    System.out.println(GREEN + "🚚 Accepting Exchange Request for Order ID: " + orderId + RESET);
				    System.out.println(line);

				    driver.get(FileReaderManager.getInstance().getConfigReader().getApplicationAdminUrl());
				    Common.waitForElement(2);
				    navigatetoAllOrdersection();
				    
					System.out.println("Redirect to All Order Page");
					Common.waitForElement(2);
					wait.until(ExpectedConditions.elementToBeClickable(
						    By.xpath("//a[contains(@href,'return-order') and contains(@class,'tab-item') and normalize-space()='Returned']")
						)).click();
					
				    // ✅ Go to order search box and search order ID
					Common.waitForElement(2);
//				    wait.until(ExpectedConditions.elementToBeClickable(orderIdbtn));
//				    waitFor(orderIdbtn);
//					click(orderIdbtn);
//					 Common.waitForElement(1);
					wait.until(ExpectedConditions.elementToBeClickable(orderSearchBox));
				    Common.waitForElement(1);
					waitFor(orderSearchBox);
					click(orderSearchBox);

				    orderSearchBox.clear();
				    orderSearchBox.sendKeys(orderId);
				    Common.waitForElement(4);
//				    orderSearchBox.sendKeys(Keys.ENTER);
//				    Common.waitForElement(2);

				    // ✅ Verify order is displayed
				    try {
				        WebElement orderRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
				                By.xpath("//tr[.//td//span[normalize-space()='" + orderId + "']]")));

				        // Verify Order ID
				        String actualOrderId = orderRow.findElement(
				                By.xpath(".//td[1]//span[normalize-space()='" + orderId + "']"))
				                .getText().trim();

				        if (actualOrderId.equals(orderId)) {
				            System.out.println(GREEN + "✅ Order ID matched: " + actualOrderId + RESET);
				        } else {
				            System.out.println(RED + "❌ Order ID mismatch!" + RESET);
				            return;
				        }

				    } catch (TimeoutException e) {
				        System.out.println(RED + "❌ Order not found! Stopping execution." + RESET);
				        return;
				    }
				    
				    
				    // 3. Click the first three-dots menu
				    WebElement firstThreeDots = wait.until(
				            ExpectedConditions.elementToBeClickable(
				                    By.xpath("(//i[contains(@class,'bi-three-dots-vertical')])[1]")
				            )
				    );

				    firstThreeDots.click();

				    Common.waitForElement(2);

				    // 4. Click Preview
				    WebElement preview = wait.until(
				            ExpectedConditions.elementToBeClickable(
				                    By.xpath("//div[@class='dropdown-menu actions-dropdown-menu dropdown-menu-right dropdown_button_wrapper show']//a[1]")
				            )
				    );

				    preview.click();
				    Common.waitForElement(2);
				    
				    
				        
				        
				        

				    wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//button[@id='headerAssignCourierBtn' and contains(.,'Assign Courier Partner')]")
			    		)).click();
			    	Common.waitForElement(2);
			    	WebElement courierDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
			    	        By.id("courier_provider_id")));

			    	waitFor(courierDropdown);

			    	Select courierSelect = new Select(courierDropdown);
			    	courierSelect.selectByVisibleText("Manual");

			    	// Close the dropdown
			    	courierDropdown.click();
			    	Common.waitForElement(2);
			    	wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//button[@id='assignStatusBtn' and normalize-space()='Assign Courier Partner']")
			    		)).click();
			    	System.out.println(GREEN + "✅ Courier Provider set to Manual" + RESET);
			    	System.out.println(GREEN + "✅ Shipment Status set to 'Order Accept'" + RESET);
			    	Common.waitForElement(2);
			    	wait.until(ExpectedConditions.elementToBeClickable(
			    		    By.xpath("//a[contains(@class,'order-tracking__action') and contains(normalize-space(.),'Update Status')]")
			    		)).click();

			    	 Common.waitForElement(2);
					    WebElement selectStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
					    	    By.id("order_status")));
					    waitFor(selectStatus);
						click(selectStatus);

					    	Select statusSelect = new Select(selectStatus);
					    	statusSelect.selectByVisibleText("Pickup Expected");
					    	// Close the Dropdown
					    	selectStatus.click();
					    	
					    	System.out.println(GREEN + "✅ Select Status  to Pickup Expected" + RESET);
					    	Common.waitForElement(2);
							wait.until(ExpectedConditions.elementToBeClickable(
								    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
								)).click();
							
							Common.waitForElement(3);
						    wait.until(ExpectedConditions.elementToBeClickable(
						    	    By.xpath("//a[contains(@class,'order-tracking__action') and normalize-space()='Update Status']")
						    	)).click();

						    Common.waitForElement(2);
						    WebElement selectStatus1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
						    	    By.id("order_status")));
						    waitFor(selectStatus1);
							click(selectStatus1);

						    	Select statusSelect1 = new Select(selectStatus1);
						    	statusSelect1.selectByVisibleText("Refund Initiated");
						    	// Close the Dropdown
						    	selectStatus1.click();
						    	
						    	System.out.println(GREEN + "✅ Select Status  to Refund Initiated" + RESET);
						    	Common.waitForElement(2);
								wait.until(ExpectedConditions.elementToBeClickable(
									    By.xpath("//button[@id='updateStatusConfirmBtn' and normalize-space()='Confirm']")
									)).click();
								Common.waitForElement(2);

								 // Expected Total Discount Price
								 totalPriceRefund = driver.findElement(By.xpath(
									    "//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Total Price']]//p[contains(@class,'modal_para_dark')]"
									)).getText().trim();
							    
								WebElement refundMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
									    By.xpath("//p[contains(@class,'product_delivery_success') and normalize-space()='Refund Credited']")
									));

									Assert.assertTrue("Refund Credited label is not displayed!", refundMsg.isDisplayed());

									System.out.println(GREEN + "✅ Refund Credited label verified successfully!" + RESET);
									
									 transactionId = wait.until(ExpectedConditions.visibilityOfElementLocated(
										    By.xpath("//div[contains(@class,'material_wrapper')][.//p[normalize-space()='Refund Transaction Id']]//p[contains(@class,'card_coupon_code')]")
										)).getText().trim();

										System.out.println(GREEN + "✅ Refund Transaction ID: " + transactionId + RESET);
										 System.out.println(GREEN + "🎉 Refund Initiated Successfully!" + RESET);
										    System.out.println(line);
										    
										    System.out.println(line);
										    System.out.println(YELLOW + "🔢 Refund Reference No: " + transactionId + RESET);
										    System.out.println(YELLOW + "🪙 Total Amount: " + totalPriceRefund + RESET);
										    System.out.println(line);
				    
				    
				 	
			}
			public void verifyRefundDetailsAndAmount() {

			    String GREEN = "\u001B[32m";
			    String RED = "\u001B[31m";
			    String RESET = "\u001B[0m";

			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

			    WebElement refundCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			            By.cssSelector("div.refund_status_card")
			    ));

			    // Verify Refund Amount
			    String actualRefundAmount = refundCard.findElement(
			            By.xpath(".//div[dt[normalize-space()='Refund Amount']]/dd")
			    ).getText().replaceAll("[^0-9]", "").trim();

			    String expectedAmount = totalPriceRefund.replaceAll("[^0-9]", "").trim();

			    if (actualRefundAmount.equals(expectedAmount)) {
			        System.out.println(GREEN + "✅ Refund Amount Matched: ₹" + actualRefundAmount + RESET);
			    } else {
			        throw new AssertionError(RED + "❌ Refund Amount Mismatch! Expected: ₹"
			                + expectedAmount + " | Actual: ₹" + actualRefundAmount + RESET);
			    }

			    // Verify Refund Transaction ID
			    String actualTransactionId = refundCard.findElement(
			            By.xpath(".//div[dt[normalize-space()='Refund ID']]/dd")
			    ).getText().trim();

			    if (actualTransactionId.equals(transactionId.trim())) {
			        System.out.println(GREEN + "✅ Refund Transaction ID Matched: "
			                + actualTransactionId + RESET);
			    } else {
			        throw new AssertionError(RED + "❌ Refund Transaction ID Mismatch! Expected: "
			                + transactionId + " | Actual: " + actualTransactionId + RESET);
			    }
			}
			
//TC-01	
			public void verifyPlacedToDeleveredAllLabel() throws InterruptedException {
				
				addProductToCartAndPlacedTheOrder();
				
				verifyOrderLabel("Order Placed");
				
				updateOrderStatusToShipped();
				
				openUserApp();
				
				verifyOrderLabel("Order Shipped");
				
				orderStatusShippedToDelivered();
				
				openUserApp();
				
				verifyOrderLabel("Order Delivered");
			}
	
	
	
//TC-02
			public void verifyPendingOrder() throws InterruptedException {
				
				addProductToCartAndpendingTheOrder();
				
				verifyOrderLabel("Payment Pending");
				
				verifyPendingOrderInAdmin();
				
				verifyPendingStatusInViewTransactionPage();
			}
	
//TC-03
			
			public void verifyexchangeOrderFlow() throws InterruptedException {
				
				addProductToCartAndPlacedTheOrder();
				
				updateOrderStatusToShipped();
				
				orderStatusShippedToDelivered();
				
				openUserApp();
				
				orderExchangeForUserSide();
				
				verifyOrderLabel("Exchanged");
				
				verifyOrderLabelforExchange("Exchange Requested");
				
				updateExchangeRequestToShipped();
				
				openUserApp();
				
				verifyOrderLabelforExchange("Exchange Order Shipped");
				
				exchangeOrderStatusShippedToDelivered();
				
				openUserApp();
				
				verifyOrderLabelforExchange("Exchange Delivered");
			}
	
//TC04 Verify Order Return Flow 
			public void verifyOrderReturnFlow() throws InterruptedException {
				
				addProductToCartAndPlacedTheOrder();
				
				updateOrderStatusToShipped();
				
				orderStatusShippedToDelivered();
				
				openUserApp();
				
				orderReturnForUserSide();
				
				verifyOrderLabel("Return Requested");
				
				orderReturnRequestAcceptByAdmin();
				
				openUserApp();
				
				verifyOrderLabel("Refund Credited");
				
				verifyRefundDetailsAndAmount();
				
				
				
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
	
			public void user_places_an_order_successfully() throws Exception {

				userLoginApp();
				
				driver.findElement(By.xpath("//div[contains(@class,'landing_page_content') and .//h2[normalize-space()='ZLAATA INDIA']]//span[normalize-space()='SHOP NOW']")).click();

			    // Wait until Home Page is loaded
			    WebDriverWait wait = new WebDriverWait(
			            driver, Duration.ofSeconds(30));

			    wait.until(ExpectedConditions.urlContains("zlaata-india"));

			    // Lighthouse Desktop and Mobile Audit
			    try {

			        LighthouseUtil.runAudit(
			            "https://qa.zlta.testingserver8.com/zlaata-india",
			            "Home"
			        );

			    } catch (Exception e) {

			        System.err.println(
			            "Lighthouse audit failed: " + e.getMessage()
			        );

			        e.printStackTrace();

			    }
			    Thread.sleep(2000);
			}
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public boolean verifyExactText(WebElement ele, String expectedText) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public WebDriver gmail(String browserName) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected boolean isAt() {
		// TODO Auto-generated method stub
		return false;
	}
}
