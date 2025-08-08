package SessionTwo;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

public class sizeCompare {
	@Test
	public void sizeComp() {
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.assertThat()
			.body("data.first_name", hasSize(6))
			.log().all();
			
	}
	@Test
	public void headerValtest () {
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.assertThat()
			.statusCode(200)
		.and()
			.contentType(ContentType.JSON)
		.and()
			.header("Connection", equalTo("keep-alive"))
			.log().all();
	}
}
