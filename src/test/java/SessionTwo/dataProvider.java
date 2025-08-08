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

public class dataProvider {
	//Creating Data Provider
	@DataProvider(name="oids")
	public Object[][] createTestData(){
		return new Object[][] {
			{2,3,7},
			{4,6,3},
			{5,7,9}
		};
	}
	//Passing values to parameters from data provider
	@Test(dataProvider = "oids")
	public void datDrivenTest (int a, int b, int c) {
		given()
			.queryParam("id", a)
			.queryParam("id", b)
			.queryParam("id", c)
		.when()
			.get("https://api.restful-api.dev/objects")
		.then()
			.assertThat()
			.statusCode(200)
			.log().all();
	}
	
	//response Specification builder

}
