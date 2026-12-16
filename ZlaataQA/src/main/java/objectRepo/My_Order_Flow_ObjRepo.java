package objectRepo;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import basePage.BasePage;

public abstract class My_Order_Flow_ObjRepo extends BasePage {
	public void waitFor(WebElement el) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
            .until(ExpectedConditions.elementToBeClickable(el));
    }
    public void type(WebElement el, String value) {
        waitFor(el); el.clear(); el.sendKeys(value);
    }
    public void click(WebElement el) {
        waitFor(el); el.click();
    }
    
    
    @FindBy(name = "email")
 	protected WebElement adminEmail;
 	
 	@FindBy(id = "password")
 	protected WebElement adminPassword;
 	
 	@FindBy(xpath = "//button[@type='submit']")
 	protected WebElement adminLogin;
 	
 	@FindBy(xpath = "//button[@id='searchBtn']")
	protected WebElement searchIcon;
	
	@FindBy(xpath = "//input[@id='globalSearchInput']")
	protected WebElement userSearchBox;
	
	
	@FindBy(xpath = "//button[contains(@class,'prod_add_to_cart') and contains(@class,'ClsSingleCart')]")
	protected WebElement addToBag;
	
	    
	@FindBy(xpath = "//button[contains(@class,'add_bag_prod_buy_now_btn') and normalize-space()='Add to Bag']")
	protected WebElement addToCartBtn;
	
	@FindBy(xpath = "//button[contains(@class,'Cls_cart_btn') and contains(@class,'header_cta_btn')]")
	protected WebElement bagIcon;
	
	@FindBy(xpath = "//button[contains(@class,'cart-summary-checkout-button') and .//span[normalize-space()='Proceed to checkout']]")
	protected WebElement continueBtn;
	
	@FindBy(xpath = "//button[contains(@class,'cart-summary-checkout-button') and .//span[normalize-space()='Pay Now']]")
	protected WebElement payNow;
	
	
	@FindBy(xpath = "//button[contains(@class,'place_order_btn') and normalize-space(text())='Place order']")
	protected WebElement placeOrderBtn;
	
	
	@FindBy(xpath = "(//input[@id='net-banking'])[1]")
	protected WebElement selectNetBank;
	
	@FindBy(xpath = "//div[@data-value='HDFC']//span[normalize-space(text())='HDFC Bank']")
	protected WebElement selectHdfcBank;
	
	@FindBy(xpath = "//a[contains(@class,'order-confirmation-action-view') and normalize-space()='View Order Details']")
	protected WebElement viewOrderDetails;
	
	 @FindBy(xpath = "//input[@id='menuSearch']")  
	 protected WebElement searchProductSortMenu;
	
	 @FindBy(xpath = "(//a[@class='nav-link active'])[1]")  
	 protected WebElement clickOrders;
	 
	
	 @FindBy(xpath = "//a[normalize-space()='Order Id']")  
	 protected WebElement orderIdbtn;
	 
	 
	 @FindBy(xpath = "//input[@id='text-filter-referenceId' and @placeholder='Search Order ID']")  
	 protected WebElement orderSearchBox;
	 
	 @FindBy(xpath = "//i[@class='las la-edit']")
	    protected WebElement editBtn;
	 
	 @FindBy(xpath = "(//select[@class='form-control orderaccept courier-filed'])[1]")  
	 protected WebElement shipmentStatus;
	 
	 @FindBy(xpath = "(//select[@class='form-control courier-provider'])[1]")  
	 protected WebElement courierProvider;
	 
	 @FindBy(xpath="//span[@data-value='save_and_back']")
	    protected WebElement saveButton;
	 
	 @FindBy(xpath="//select[@class='form-control order-status']")
	    protected WebElement orderStatus;
	
	 @FindBy(xpath="(//div[contains(@class,'popup_containers_cls_btn')])[5]")
	    protected WebElement closeBtn;
	 @FindBy(xpath = "(//span[normalize-space()='Orders'])[1]")
	    protected WebElement order;
	 @FindBy(xpath = "(//li[normalize-space()='All Orders'])[1]")
	    protected WebElement allOrders;
	 
	 @FindBy(xpath="//button[contains(@class,'account_icon_btn')]")
	    protected WebElement myProfileIcon;
	 
	 @FindBy(xpath="(//h2[normalize-space()='My Orders'])[1]")
	    protected WebElement myOrdersBtn;
	 
	 @FindBy(xpath="(//label[normalize-space()='Wrong Item Delivered'])[2]")
	    protected WebElement exchangeReason;
	
	 @FindBy(xpath="(//button[normalize-space()='Exchange Item'])[1]")
	    protected WebElement exchangeItemBtn;
	
	 @FindBy(xpath="//button[contains(@class,'Cls_exchangeContinue') and .//span[normalize-space()='Continue']]")
	    protected WebElement exchangeBtn;
	 
	 @FindBy(xpath="//button[contains(@class,'Cls_exchangeConfirm') and .//span[normalize-space()='Confirm Exchange']]")
	    protected WebElement confirmExchangeBtn;
	 
	 @FindBy(xpath="//select[@name='item[1][courier_provider_status]']")
	    protected WebElement exShipmentStatus;
	
	 @FindBy(xpath="//select[@name='item[1][status]']")
	    protected WebElement exchangeStatus;
	 
	 @FindBy(xpath="//label[normalize-space()='Incorrect size Ordered']")
	    protected WebElement selectReason;
	 
	 @FindBy(xpath="//button[contains(@class,'order_return_continue_btn')]")
	    protected WebElement continueexchaneBtn;
	 
	 @FindBy(xpath="//button[contains(@class,'order_return_flow_continue_btn')]")
	    protected WebElement continueReturnBtn;
	 
	 
	 @FindBy(xpath="(//label[normalize-space()='Wrong size/color received'])[1]")
	    protected WebElement returnReason;
	 
			 @FindBy(xpath="(//label[normalize-space()='Replacement or exchange already arranged'])[1]")
			    protected WebElement cancelreturnReason;
			 
	 @FindBy(xpath="(//button[contains(@class,'Cls_ReturnCheckoutContinue') and .//span[normalize-space()='Continue']])[1]")
	    protected WebElement confirmReturnBtn;
	 
	 @FindBy(xpath="(//button[contains(@class,'Cls_ReturnCheckoutConfirm') and .//span[normalize-space()='Confirm Return']])[1]")
	    protected WebElement lastconfirmReturnBtn;
	
	 
}
