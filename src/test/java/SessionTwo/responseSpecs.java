package SessionTwo;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import org.hamcrest.Matchers;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.restassured.builder.*;
import io.restassured.specification.*;

public class responseSpecs {
		
	//response Specification builder
	ResponseSpecification checkStatusAndContentType = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	
	@Test
	public void headerValtest () {
		given()
			.queryParam("page", "2")
		.when()
			.get("https://reqres.in/api/users")
		.then()
			.assertThat()
			.spec(checkStatusAndContentType)
			.log().all();
	}

}
