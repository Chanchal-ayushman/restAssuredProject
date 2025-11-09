package day8;
import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class UpdateUser {
	
	
	@Test()
	public void testUpdateUser(ITestContext context)
	{
		Faker fake= new Faker();
		String name=fake.name().fullName();
		String email=fake.internet().emailAddress();
		
		//create data to pass in post request
		
		JSONObject data= new JSONObject();
		data.put("name", name);
		data.put("gender", "FeMale");
		data.put("email", email);
		data.put("status", "active");
		
		
		int id=(int) context.getSuite().getAttribute("User_id");
		String token="2908587469c1d32fb11d44b230096a98a4ff0d783743617472bd1dd5f557595e";
		given()
		.headers("Authorization","Bearer "+token)
		.contentType("application/json") 
		.pathParam("id", id)
		.body(data.toString())
		
		
		.when()
		.put("https://gorest.co.in/public/v2/users/{id}")
		
		
		.then()
		.statusCode(200)
		.log().all();
		
		
		
		
	}
}
