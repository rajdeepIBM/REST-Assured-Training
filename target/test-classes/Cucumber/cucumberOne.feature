Feature:	Validation of GET method
	Scenario: Send a valid request to get user details
		Given I send the request to user details
		Then Response will return wit status code 200 and first_name is Janet