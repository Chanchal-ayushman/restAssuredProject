package day8;
import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class GetUserDetails {
	
	@Test()
	public void testGetUserDetails(ITestContext context)
	{
		
		//int id=(int) context.getAttribute("User_id"); // that should come from create user api
		int id=(int) context.getSuite().getAttribute("User_id");  // available suite level
		
		String token="2908587469c1d32fb11d44b230096a98a4ff0d783743617472bd1dd5f557595e";
		
		given()
		  .headers("Authorization","Bearer "+token) 
		  .pathParam("id", id)
		
		
		.when()
		  .get("https://gorest.co.in/public/v2/users/{id}")
		
		
		.then()
		.statusCode(200)
		.log().all();
	}
	

}
