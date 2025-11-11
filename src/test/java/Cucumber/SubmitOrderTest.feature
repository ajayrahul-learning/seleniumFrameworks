
@tag
Feature: Purchase the order from Ecommerce Website
  I want to use this template for my feature file

Background:

Given I landend on Ecommerce Page


  @SubmitOrder
  Scenario Outline: Positive Test for Submitting the order
    Given Logged in with username <name> and password <password>
    When I add product <productName> from Cart
    And checkout <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

    Examples: 
    |name                        | password       | productName       |
    |rahulshettyexample@gmail.com| #Rahulshetty@1 | ADIDAS ORIGINAL|
