Feature: Adactin hotel app

Background:
    Given Browser should be launched
@Login
Scenario Outline: Login
#Given User should be present at Adactin application
When User enters the "<username>" in the username field
And User enters the "<password>" in the password field
And User clicks on login button
Then User should get navigated to Search hotel page

Examples:
 | username | password |
 | Arthi    | 1234 |
 | Sree     | 5678 |
 | Daniel00 | 0987654321 |

@SearchHotels
Scenario: Search Hotel
#Given User should be present at Search hotels page
When User should select a location from the location dropdown