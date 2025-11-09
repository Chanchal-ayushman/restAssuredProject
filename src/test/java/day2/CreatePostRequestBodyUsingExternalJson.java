package day2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class CreatePostRequestBodyUsingExternalJson    {
	
	
	//Create Body using External Json file.
	
		/*1. First create file name as body.json and add data in json format
		 *2. Open the file
		 *3. Read the file using FileReader class
		 *4. using JSONTokener class to extract data in json format.
		 *5. Give the data to Post request body by JSONObject class.
		 */
	
	// important way to pass body in Post request--- most important
	@Test()
	public void testPostRequestUsingExternalJson() throws FileNotFoundException
	{
	
	// open the file
	File f= new File(".\\body.json");
	
	//read the file
	FileReader fr=new FileReader(f);
	
	//using this we can extract data in json format
	JSONTokener js= new JSONTokener(fr);
	
	//
	JSONObject data= new JSONObject(js);
	
	//Same below details is used in Post request in all
	
			given()
			 .contentType("application/json")
			 .body(data.toString()) // convert data firstly in to string then we can send body to post request
			 
			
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
	

}
