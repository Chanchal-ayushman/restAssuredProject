package day1;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class HTTPRequest {
	
	//Rest Assured:- Rest Assured is an API/Library through which we can automate RestAPI.
	
	//Pre-requisites:- Java, Eclipse, TestNG, Maven
	
	//dependenies:-
	/*rest assured
	 * Json-path
	 * json
	 * gson
	 * testng
	 * scribejava-apis
	 * json-schema-validator
	 * xml-schema-validator
	 */
	
	//https request:-
	/*Get
	 * Post
	 * Put
	 * delete
	 */
	
	//Gekin Keywords:
	/*given():- content type, set, cookies, add auth, add param, set headers info etc for pre requisites.
	 * when():- get, post, put, delete, URLS for sending request
	 * then():- validate status code, extract response, extract header cookies and response body for validation.
	 */
	
	
	// static package need to import in every test case, otherwise it shows error.
	/*import static io.restassured.RestAssured.*;
      import static io.restassured.matcher.RestAssuredMatchers.*;
      import static org.hamcrest.Matchers.*; 
	 */
	
	// https://petstore.swagger.io/---> for Pratice
	
	//Get Request
	
	@Test
	void getUser()
	{
	
	given()
	
	.when()
	  .get("https://reqres.in/api/users?page=2")
	  
	.then()
	  .statusCode(200)
	  .body("page", equalTo(2));
	}
	  

}
