package day3;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;


public class HeaderDemo {
	
	
//validate the header value	
@Test()
public void testHeaderDemo()
 {
	 given()
	  
	 
	 .when()
	    .get("https://www.google.com/")
	    
	 .then()
	   .header("Content-Type", "text/html; charset=ISO-8859-1")
	   .header("Server", "gws")
	   .log().headers();
	 
 }
	 
//get the value from single or specific header--- not so important
	 
	 @Test()
	public void getHeader() 
	
	{
	 Response res=given()
	 
	 .when()
	  .get("https://www.google.com/");
	 
	 
	 String headervalue=res.getHeader("Content-Type");
	 System.out.println("Content-Type header value is: "+headervalue);
	  
	  
	}
	  
	 

	 
	 
	  
	 
	 
 
 }
	
	
	
	
	


