package SessionOne;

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

public class RestAssuredBasicOne {
	
	@Test
	public void getTestOne() {
		Response res = RestAssured.get("https://petstore.swagger.io/v2/pet/findByStatus?status=pending");
//		System.out.println(res.getBody());
		System.out.println(res.asPrettyString());
		System.out.println(res.getStatusCode());
		
		int statusCode = res.statusCode();
		Assert.assertEquals(statusCode, 200);
		System.out.println("test one!!!");
	}
	
	@Test
	public void getTestTwo () {
//		String resp = RestAssured 
//				.get("https://petstore.swagger.io/v2/pet/findByStatus?status=pending")
//				.then().extract().body().toString();
		
		given()
		.when()
			.get("https://petstore.swagger.io/v2/pet/findByStatus?status=pending")
		.then()
			.statusCode(200)
			.body("status", hasItems("pending"));
		System.out.println("test two!!!");
//		System.out.println(resp);
	}
	
	@Test
	public void postTest() {
		baseURI = "https://petstore.swagger.io/v2";
		File jsonBody = new File("src/test/resources/payloads/postOne.json");
		given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(jsonBody)
		.when()
			.post("/pet")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test
	public void putTest () {
		baseURI = "https://petstore.swagger.io/v2";
		File jsonBody = new File("src/test/resources/payloads/postOne.json");
		given()
//			.contentType(ContentType.JSON)
			.header("Content-Type","application/json")
			.accept(ContentType.JSON)
			.body(jsonBody)
		.when()
			.put("/pet")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test
	public void deleteTest() {
		given()
			.accept(ContentType.JSON)
			.header("api-key","special-key")
		.when()
			.delete("https://petstore.swagger.io/v2/pet/9223372036854766625")
		.then()
			.statusCode(200)
			.log().all();
			
	}
	@Test
	public void extractTest() {
		baseURI = "https://petstore.swagger.io/v2";
		File jsonBody = new File("src/test/resources/payloads/postOne.json");
		Long petId = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(jsonBody)
		.when()
			.post("/pet")
		.then()
			.extract().path("id");
		

		given()
		.accept(ContentType.JSON)
		.header("api-key","special-key")
		.pathParam("petIdVal", petId)
		.log().all()
	.when()
		.delete("https://petstore.swagger.io/v2/pet/{petIdVal}")
	.then()
		.statusCode(200)
		.log().all();
	}
}
