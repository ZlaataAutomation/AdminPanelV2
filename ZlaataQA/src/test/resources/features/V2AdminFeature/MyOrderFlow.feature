Feature: My Order Flow Status Verification.
 @Order
  @TC_UI_Zlaata_Order_01
  Scenario Outline: TC_UI_Zlaata_Order_01 |Verify order status labels for Placed, Shipped, and Delivered orders.| "<TD_ID>"

    Given User places an order successfully
    Then Order status is updated to Placed, Shipped, and Delivered, verify the corresponding status labels.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_01  |
      
       @Order
  @TC_UI_Zlaata_Order_02
  Scenario Outline: TC_UI_Zlaata_Order_02 |Verify order status labels  for pending orders.| "<TD_ID>"

    Given Order status is updated to pending, verify the corresponding status labels.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_02  |
      
       @Order
  @TC_UI_Zlaata_Order_03
  Scenario Outline: TC_UI_Zlaata_Order_03 |Verify exchange order status labels  for Exchange, Shipped, and Delivered statuses.| "<TD_ID>"

    Given User exchanges a product successfully
    Then After admin changes the status to Exchange Order Shipped and later to Exchange Order Delivered, respective status labels should be displayed.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_03  |
      
       @Order
  @TC_UI_Zlaata_Order_04
  Scenario Outline: TC_UI_Zlaata_Order_04 |Verify return order status labels and email for return flow statuses.| "<TD_ID>"

    Given User returns a product successfully.
    When Admin accepts the return request, the Order Return flow status labels and email should be displayed.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_04  |
      
       @Order
  @TC_UI_Zlaata_Order_05
  Scenario Outline: TC_UI_Zlaata_Order_05 |Verify the RTO Order status labels Flow.| "<TD_ID>"

    Given the Admin verifies the RTO order status flow.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_05  |
      @Order
  @TC_UI_Zlaata_Order_06
  Scenario Outline: TC_UI_Zlaata_Order_06 |Verify the RTO Order status labels Flow for an exchange order before delivered.| "<TD_ID>"

    Given the Admin verifies the RTO order status labels flow for an exchange order before the order is delivered.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_06  |
             @Order
  @TC_UI_Zlaata_Order_07
  Scenario Outline: TC_UI_Zlaata_Order_07 |Verify order status labels  for Canceled orders.| "<TD_ID>"

    Given Order status is updated to Canceled, verify the corresponding status labels.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_07  |
                 @Order
  @TC_UI_Zlaata_Order_08
  Scenario Outline: TC_UI_Zlaata_Order_08 |Verify order status labels  for Failed orders.| "<TD_ID>"

    Given Order status is updated to failed, verify the corresponding status labels.

    Examples:
      | TD_ID               |
      | TD_UI_Zlaata_Order_08  |