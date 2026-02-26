Feature: Register to Mobipaid
 
Background: 
   Given User is on Mobipaid register page "https://stage.mobipaid.com/en/register"


@RegisterMobiPaidPositive
Scenario Outline: Positive Register
  When the user enters firstname "<firstname>" and lastname "<lastname>" and email "<email>" and password "<password>" and company name "<companyname>" and phone number "<phonenumber>" and country "<country>"
  And user clicks on agreement checkbox on register page and next step button on Mobipaid register page
  Then the user should be on the nextstep

  Examples:

    | firstname    | lastname |email                     |password |companyname|phonenumber|country  |
    | Jonathan     | Regan    |jonathanregan582@gmail.com|Abcdef@12|Halo       |818326755  |Indonesia|