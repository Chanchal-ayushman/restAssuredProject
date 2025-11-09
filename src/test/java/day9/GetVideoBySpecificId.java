package day9;

import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class GetVideoBySpecificId {
	
	@Test()
	public void GetUserBySpecificID(ITestContext context)
	{
     int id=(int) context.getSuite().getAttribute("User_id");  // available suite level
		
     String token="eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTc0MjM4ODczMCwiZXhwIjoxNzQyMzkyMzMwfQ.HfhnjzpAEanK1U4goK4HEURkF0MN4tQ7VAqWnAHQjSs";
		
		given()
		  .headers("Authorization","Bearer "+token) 
		  .pathParam("id", id)
		
		
		.when()
		
		  .get("https://videogamedb.uk:443/api/videogame/{id}")
		  
		
		
		.then()
		.statusCode(200)
		.log().all();
		
		
	}

}
