package day8;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;

public class CreateUser {
	
	
	@Test
	public void testCreateUser(ITestContext context)
	{
		//To create fake data, we are fake classes
		Faker fake= new Faker();
		String name=fake.name().fullName();
		String email=fake.internet().emailAddress();
		
		//create data to pass in post request
		
		JSONObject data= new JSONObject();
		data.put("name", name);
		data.put("gender", "Male");
		data.put("email", email);
		data.put("status", "inactive");
		
		
		
		String token="2908587469c1d32fb11d44b230096a98a4ff0d783743617472bd1dd5f557595e";
		
	
		 int id =given()
		  .headers("Authorization","Bearer "+token)  //Pass token for Authorization
		
		  .contentType("application/json")  // mandatory 
		  .body(data.toString())  // Pass data 
		
		
		.when()
		  .post("https://gorest.co.in/public/v2/users")
		  .jsonPath().getInt("id");      // this method is used to generate Id
		
		
		System.out.println("Id number is:  "+id);
		
		
		//context.setAttribute("User_id", id);  // creating global variable then can we use in other class as well. //this is available only test level
		
		context.getSuite().setAttribute("User_id", id); // variable is available suite level.
		
	}

}
