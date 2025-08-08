package SessionThree;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class cucumberOne {
	private ValidatableResponse valRsp;
	int statusCode = 200;
	@Given("I send the request to user details")
	public void i_send_the_request_to_user_details() {
		
		valRsp = given()
					.contentType(ContentType.JSON)
				.when()
				.get("https://reqres.in/api/users?page=1").then();
		
	    // Write code here that turns the phrase above into concrete actions
        // throw new io.cucumber.java.PendingException();
	}

	@Then("Response will return wit status code {int} and first_name is Janet")
	public void response_will_return_wit_status_code_and_first_name_is_janet(Integer statusCode) {
		
		valRsp.assertThat()
		.statusCode(statusCode)
		.body("data[1].first_name", equalTo("Janet"))
		.log().all();
		
	    // Write code here that turns the phrase above into concrete actions
		//throw new io.cucumber.java.PendingException();
	}
}
