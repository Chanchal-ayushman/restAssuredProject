package day2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.ArrayList;
import java.util.HashMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class CreatePostRequestPassBodyByJson {
	
	@Test()
	public void testPostUsingJsonObject()
	{
		

		JSONObject data= new JSONObject();
		data.put("name", "Rahul");
		data.put("location", "chennai");
		data.put("phone", "38763767");
		
		String courseArr[]= {"C#","Python"};
		data.put("course",courseArr);
		
		
		//Same below details is used in Post request in all
		
		given()
		 .contentType("application/json")
		 .body(data.toString()) // convert data firsly in to string then we can send body to post request
		 
		
		.when()
		  .post("https://reqres.in/api/users")
		  
		
		.then()
		  .statusCode(201)
		  .body("name",equalTo("Rahul"))
		  .body("location",equalTo("chennai"))
		  .body("phone",equalTo("38763767"))
		  .body("course[0]",equalTo("C#"))
		  .body("course[1]",equalTo("Python"))
		  .log().all();
		
	}
	


}
