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

public class exerciseOne {
	@DataProvider (name = "dpOne")
	public Object[][] createTestData(){
		return new Object[][] {
			{"objects"},
		
		};
	}
	ResponseSpecification checkStatusAndContentType = new ResponseSpecBuilder()
															.expectStatusCode(200)
															.expectContentType(ContentType.JSON)
															.expectHeader("Server", "cloudflare")
															.build();
	@SuppressWarnings("unchecked")
	@Test(dataProvider = "dpOne")
	public void exeOne (String str) {
//		Response resp = given()
		given()
			.pathParam("val", str)
			.log().all()
		.when()
			.get("https://api.restful-api.dev/{val}")
		.then()
			.assertThat()
			.spec(checkStatusAndContentType)
//			.extract().response();
//			.body(".size()", hasSize(6))
			.body("size()",is(13))
			.log().all();
//			.extract().path("id");
//		System.out.println(resp.size())

	}
}
