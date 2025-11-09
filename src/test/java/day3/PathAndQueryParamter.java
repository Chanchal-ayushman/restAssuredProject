package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class PathAndQueryParamter {
	
	
	/* Path Parameter: Bascailly rooting the request where it go
	 * Query Parameter: Filter the data so once it is reached the destination.
	 * 
	 * URL: https://reqres.in/api/users?page=2&id=429
	 * here https://reqres.in/ is a domain
	 * api/users--> this path parameter
	 * ?page=2--> this is query parameter
	 * https://gorest.co.in/--- site to get dummy api
	 */
	
	@Test()
	void testPathAndQueryParamater()
	
	{
		given()
		 .pathParam("mypath", "users")  // path paramters
		 .queryParam("page", 2)         //query Parameters
		 //.queryParam("id", 736)         //query Parameters
		 
		.when()
		  .get("https://reqres.in/api/{mypath}")
		
		.then()
		 .statusCode(200)
		 .log().all();
		
		
	}
	
}
