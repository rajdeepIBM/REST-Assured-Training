package SessionFour;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class GraphQLExampleOne {
	
	@Test
	public void queryExample() {
		baseURI = "https://rahulshettyacademy.com/gq/graphql";
		given()
			.header("content-type","application/json")
			.body("{\"query\":\"query{\\n  character(characterId: 14864){\\n    name\\n    type\\n    status\\n    species\\n    gender\\n    location{\\n      name\\n    }\\n  }\\n}\",\"variables\":null}\r\n"
					+ "")
		.when()
			.post()
		.then()
			.assertThat()
			.statusCode(200)
			.log().all();
	}
	
	@Test
	public void mutationExample() {
		baseURI = "https://rahulshettyacademy.com/gq/graphql";
		given()
			.header("content-type","application/json")
			.body("{\"query\":\"mutation{\\n  createEpisode(episode: {name: \\\"Panchayat\\\", air_date: \\\"20-4-2024\\\", episode: \\\"5\\\"})\\n  {\\n    id\\n  }\\n}\",\"variables\":null}")
		.when()
			.post()
		.then()
			.assertThat()
			.statusCode(200)
			.log().all();
	}
}
