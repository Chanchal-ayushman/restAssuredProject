package day9;
import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;


import io.restassured.response.Response;

public class CreateNewVideoGame {
	
	@Test
	public void testCreateNewVideoGame()
	{
		
		JSONObject data= new JSONObject();
		data.put("id", "200");
		data.put("name", "Chanchal");
		data.put("releaseDate", "2022-04-23 23:59:59");
		data.put("reviewScore", "90");
		data.put("category", "Driving");
		data.put("rating", "Mature");
		
		
		String token="eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTc1Njk4ODU4NiwiZXhwIjoxNzU2OTkyMTg2fQ.xUkV-oUiX1BwHpyz5O0_ssiSCPME21fj-MfQ8gEvxXQ";
		
		int id=given() // return the response in json format
		
		.headers("Authorization","Bearer "+token) 
		.accept("application/json")
		.contentType("application/json")
		.body(data.toString())
		
		.when()
		.post("https://videogamedb.uk:443/api/videogame")
		.jsonPath().getInt("id");
		
		System.out.println("name number is:  "+id);
		
		

		//context.getSuite().setAttribute("User_id", id);
	}

		
// when we have data to compare and run time		
		/*.then()
		.statusCode(200)
		.log().all()
		.extract().response();
		//firstly convert json to string, and conpare the string 
		String jsonString=res.asString();
		Assert.assertEquals(jsonString.contains("Record save successfully"), true);
		
		*/
}
	




