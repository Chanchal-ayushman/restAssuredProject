package day4;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ParsingJsonResponseData {
	
	//Approach1 ---> Not so important 
	
	/* Json Path finder link: https://jsonpathfinder.com/
	 *  just the copy the json path and find the json value for comparison, suppose we have multiple titles.
	 *  while copy the output just ignore the x and rest can be copy. 
	 */
	
	
	@Test(priority=1)
	public void testJsonResponse()
	{
		given()
		 
		
		.when()
		  .get("https://dummy-json.mock.beeceptor.com/posts")
		
		.then()
		 .body("[2].title",equalTo("Data Science Fundamentals"));
	}
		
		
		//Approach 2 ----most important
	//Here we store the response in a variable and validate by testNG assertion
		
		
	@Test(priority=2)
		public void testJsonResponseApprach2()
		{
		  Response res=given()
			
			
		  .when()
			.get("https://dummy-json.mock.beeceptor.com/posts");
		  
		  Assert.assertEquals(res.getStatusCode(), 200);   // validation 1-->status code
		  
		//validation 2-- header
		  //Assert.assertEquals(res.header("Content-Type"), "text/html; charset=ISO-8859-1"); 
		  
		//validation 3--> body
		  /*firstly use jsonPath method and by using get method get the value and then covert in to string
		  */
		  Assert.assertEquals(res.jsonPath().get("[2].title").toString(), "Data Science Fundamentals");   
		  
		  //validation 4, requirement-->we have to capture title of all users and print--> do by JSONArray class
		  /* first convert JSONArray object into string--> by using tostring() method
		   * 
		   * 
		   */
		  
		
		  
		  JSONArray obj = new JSONArray(res.asString());
			for(int i=0;i<obj.length();i++)
			{
			String title  = obj.getJSONObject(i).get("title").toString();	
			System.out.println(title);
			
			if (title.equals("iOS App Development1111"))
			{
				System.out.println("title is available");
				break;
				
			}
			else {
				System.out.println("not available");
			}
			
			}
		 
	
		
		  
		 
		  
		  
			
			
			
		}
		 
		  
		  
	}


