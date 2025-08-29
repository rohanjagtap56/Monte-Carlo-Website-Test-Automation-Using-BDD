Feature: Check Add to Cart Functionality

@CartPositive
 Scenario: User successfully adds item to cart
 When User clicks on Mens Navigation and selects a product
 And clicks on add to bag option
 Then The cart should contain the item

@CartNegative
Scenario: User does not add any item to cart
When User clicks on Mens Navigation and selects a product
Then The cart should be empty
