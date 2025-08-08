Feature: Validation of Get Method with Examples

	Scenario Outline: Send valid Request to get the details of user
		Given I send a valid request to get user details
		Then the response will return <statusCode> and <id> and email "<employee_email>" and First name "<employee_firstname>" and last name "<employee_lastName>"
		
		Examples:
		|statusCode|id|employee_email          |employee_firstname|employee_lastName|
		|200       |2 |janet.weaver@reqres.in  |Janet             |Weaver           |
		|200       |3 |emma.wong@reqres.in     |Emma              |Wong             |
		|200       |4 |eve.holt@reqres.in      |Eve               |Holt             |
		|200       |5 |charles.morris@reqres.in|Charles           |Morris           |
