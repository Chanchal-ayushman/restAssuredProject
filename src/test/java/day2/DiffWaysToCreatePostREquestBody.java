package day2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class DiffWaysToCreatePostREquestBody {
	
	// Post request body using HashMap--> this is suitable for short data
	
	@Test(priority=1)
	public void testPostUsingHashMap()
	{
		
		HashMap data= new HashMap();
		data.put("name", "Rahul");
		data.put("location", "chennai");
		data.put("phone", "38763767");
		
		String courseArr[]= {"C#","Python"};
		data.put("course",courseArr);
		
		given()
		 .contentType("application/json")
		 .body(data)
		 
		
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
	

	//delete the student recorss
	@Test(priority=2)
	public void deleteTestData()
	{
		
		HashMap data= new HashMap();
		data.put("name", "Chanchal");
				
		Response res=given()
		.auth().basic("", "")
		.headers("Authenicaition", "Bearier"+"hghgfghf")
		.pathParam("MyPath", "users")
		.queryParam("Page", "4")
		
		.contentType("application/json")
		.body(data)
		
		.when()
		  .get("https://reqres.in/api/{MyPath}")
			  
			  
		  .then()
		    .statusCode(204)
		    .extract().response();
		
		String name=res.jsonPath().getString("name");
		
		Assert.assertEquals(name,"chanchal");
		
		  
	}
	

	
	
	
	

}
