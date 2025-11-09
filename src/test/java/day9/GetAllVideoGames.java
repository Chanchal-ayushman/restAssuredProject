package day9;

import static io.restassured.RestAssured.given;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class GetAllVideoGames {
	@Test()
	public void test_getAllVideoGames()
	{
		
		given()
		
		.when()
		.get("https://videogamedb.uk:443/api/videogame")
		
		
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	
	@Test(priority=2)
	public void tes()
	{
		
		given()
		.auth().oauth2("")
		
		.when()
		.get("https://videogamedb.uk:443/api/videogame")
		
		
		.then()
		.statusCode(200)
		.body("name",equalTo("chanchal"))
		.header("","")
		.log().all();
		
	}
	
}
