package day3;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

// cookie value is not being same, it is keep changing every time


// we are validate the cookie value
//@Test(priority=1)
public class cookieDemo {
	
	 
	
	public void testcookie()
	{
		given()
		
		.when()
		   .get("https://www.google.com/")
		
		.then()
		 .cookie("AEC", "AVcja2eEWk_B_a4lObORWd7CJUIcby3rDi-ytkQYUVTDJGGPEUpoRiZYZg")
		 .log().cookies();
		
		
	}


// cookie information and store in variable and print on screen---- not so important
	
@Test(priority=2)
public void getCookieInfo()
{
	Response res=given()
	 
	
	.when()
	  .get("https://www.google.com/");
	  
	  //single cookie info
	  String cookie_value=res.getCookie("AEC");
      System.out.println("Cookie value is ++++++++++++  " +cookie_value);
}

//To Get multiple cookie Info
@Test(priority=3)
public void getCookiesInfo()
{
	Response res=given()
	 
	
	.when()
	  .get("https://www.google.com/");
	  
	  //single cookie info
	  Map<String, String> cookie_value=res.getCookies();
	  System.out.println(cookie_value.keySet()); // used to return all key values from hashmap
	  
	  for(String val:cookie_value.keySet())
	  {
		  String value=res.getCookie(val);
		  System.out.println(val+ "   "  +value);
		  
	  }
      
}



}

