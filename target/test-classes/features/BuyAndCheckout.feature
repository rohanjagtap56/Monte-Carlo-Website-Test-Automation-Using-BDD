Feature: User Buy and Checkout

@CheckoutPositive
Scenario: Checkout with complete details
Given User is on the Item buy Page
When User Click on Buy it now
And User Enter Details in the form
Then User clicks Pay now

@CheckoutNegative
Scenario: Checkout without entering details
Given User is on the Item buy Page
When User Click on Buy it now
And User does not enter any details
Then Error messages should be displayed for all required fields
