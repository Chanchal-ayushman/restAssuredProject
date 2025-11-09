package day5;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class AuthenticationAndAuthorization {
	
	
	/* Authentication--> user is valid and not
	 * Authorization--> what user can access
	 * Basic, Digest and Preempive are simililiar just pass username and Password.
	 */
	
	
	//Basic authentication-->we use username and Password
	
	@Test(priority=1)
	public void testBasicAuth()
	{
		given()
		  .auth().basic("postman","password")
		
		.when()
	        .get("https://postman-echo.com/basic-auth")
	       
		
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true))
		.log().all();
	}
	
	//Digest authentication---> use username and Password
	@Test(priority=2)
	public void testDigestAuth()
	{
		given()
		  .auth().digest("postman","password")
		
		.when()
	        .get("https://postman-echo.com/basic-auth")
	       
		
		.then()
		.statusCode(200)
		.body("authenticated", equalTo(true))
		.log().all();
	}
	
	//Digest authentication---> use username and Password
		@Test(priority=3)
		public void testPreempiveAuth()
		{
			given()
			  .auth().preemptive().basic("postman","password")
			
			.when()
		        .get("https://postman-echo.com/basic-auth")
		       
			
			.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().all();
		}
		
		
		//Bearer token authentication-->use header name and token value
		
				@Test(priority=4)
				public void testBearertokenAuthentication()
				{ 
					
					String bearerToken="24phfehfgdhegwhjwhfgywgrgrg";
					given()
					  .headers("Authenication", "Bearer "+bearerToken)
					
					.when()
				        .get("url")
				       
					
					.then()
					.statusCode(200)
					.log().all();
				} 
				
				 
				 
		
		//OAuth 1.0 authentication--> need to pass Consumer Key, Consumer Secret, Access Token, Token Secret--> old authentication not use 
		
		@Test(priority=5)
		public void testOAuth1Authentication()
		{
			given()
			  .auth().oauth("Consumer Key","Consumer Secret", "Access Token", "Token Secret")
			
			.when()
		        .get("url")
		       
			
			.then()
			.statusCode(200)
			.log().all();
		} 
		
		
		//OAuth 2.0 authentication--> need to pass only token 
		
				@Test(priority=5)
				public void testOAuth2Authentication()
				{
					given()
					  .auth().oauth2("token value")
					
					.when()
				        .get("url")
				       
					
					.then()
					.statusCode(200)
					.log().all();
				} 
				
				
				
				//API Key authentication--> need to pass  key and value along with either Header or QueryParameter)
				
				@Test(priority=6)
				public void testAPIKeyAuthentication()
				{
					given()
					  .queryParam("key", "value")
					
					.when()
				        .get("url")
				       
					
					.then()
					.statusCode(200)
					.log().all();
				} 
				
				

}
