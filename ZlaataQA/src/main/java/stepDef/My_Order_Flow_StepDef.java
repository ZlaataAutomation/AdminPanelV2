package stepDef;

import context.TestContext;
import io.cucumber.java.en.*;
import pages.My_Order_Flow;
public class My_Order_Flow_StepDef {
	TestContext testContext;
	My_Order_Flow orderflow;
	


	public My_Order_Flow_StepDef(TestContext context) {
		testContext = context;
		orderflow = testContext.getPageObjectManager().getMy_Order_Flow();
	}
//TC-01	

		@Given("User places an order successfully")
		public void user_places_an_order_successfully() throws Exception {
	//		orderflow.user_places_an_order_successfully();
		}

		@Then("Order status is updated to Placed, Shipped, and Delivered, verify the corresponding status labels.")
		public void order_status_is_updated_to_placed_shipped_and_delivered_verify_the_corresponding_status_labels() throws InterruptedException {
		    orderflow.verifyPlacedToDeleveredAllLabel();
		}

//TC-02

		@Given("Order status is updated to pending, verify the corresponding status labels.")
		public void order_status_is_updated_to_pending_verify_the_corresponding_status_labels() throws InterruptedException {
			orderflow.verifyPendingOrder();
		}

//TC-03

		@Given("User exchanges a product successfully")
		public void user_exchanges_a_product_successfully() throws InterruptedException {
orderflow.verifyexchangeOrderFlow();
		}

		@Then("After admin changes the status to Exchange Order Shipped and later to Exchange Order Delivered, respective status labels should be displayed.")
		public void after_admin_changes_the_status_to_exchange_order_shipped_and_later_to_exchange_order_delivered_respective_status_labels_should_be_displayed() {

		}

//TC-04
	
		@Given("User returns a product successfully.")
		public void user_returns_a_product_successfully() {

		}

		@When("Admin accepts the return request, the Order Return flow status labels and email should be displayed.")
		public void admin_accepts_the_return_request_the_order_return_flow_status_labels_and_email_should_be_displayed() {

		}

//TC-05

		@Given("the Admin verifies the RTO order status flow.")
		public void the_admin_verifies_the_rto_order_status_flow() {

		}
//TC-06
	
		@Given("the Admin verifies the RTO order status labels flow for an exchange order before the order is delivered.")
		public void the_admin_verifies_the_rto_order_status_labels_flow_for_an_exchange_order_before_the_order_is_delivered() {

		}
//TC-07

		@Given("Order status is updated to Canceled, verify the corresponding status labels.")
		public void order_status_is_updated_to_canceled_verify_the_corresponding_status_labels() {

		}

//TC-08
		@Given("Order status is updated to failed, verify the corresponding status labels.")
		public void order_status_is_updated_to_failed_verify_the_corresponding_status_labels() {

		}










	
	
}
