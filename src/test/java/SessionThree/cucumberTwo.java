package SessionThree;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItems;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

public class cucumberTwo {
private ValidatableResponse validatableResponse;
	
	@Given("I send a valid request to get user details")
	public void i_send_a_valid_request_to_get_user_details() {
		validatableResponse = given()
				.contentType(ContentType.JSON)
				.header("x-api-key","reqres-free-v1")
			.when()
				.get("https://reqres.in/api/users?page=1").then();
	}

	@Then("the response will return {int} and {int} and email {string} and First name {string} and last name {string}")
	public void the_response_will_return_and_and_email_and_first_name_and_last_name(Integer expectedStatusCode, Integer expectedId, String expectedEmail, String ExpectedFirstName, String ExpectedLastName) {
		validatableResponse.assertThat()
		.statusCode(expectedStatusCode)
		.body("data.id",hasItems(expectedId))
		.body("data.email",hasItems(expectedEmail))
		.body("data.first_name",hasItems(ExpectedFirstName))
		.body("data.last_name",hasItems(ExpectedLastName))
		.log().all();
		
	}
}
