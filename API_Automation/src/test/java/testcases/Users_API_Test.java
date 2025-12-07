package testcases;

import io.restassured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.Test;

public class Users_API_Test {

	//https://rest-assured.io/ 
	//https://jsonpathfinder.com/   - to find the path of any index
	
	@Test(priority = 2, enabled = false)
	public void getAllUsers() 
	{
		// Base URL
        RestAssured.baseURI = "https://api.bsparksoftwaretechnologies.com";

        // GET request
        Response response = given().contentType("application/json")
                                .when()
                                .get("api/users")
                                .then()
                                 .statusCode(200)
                                .extract().response();

        // Print response
        System.out.println(response.asPrettyString());
        
        //System.out.println(response.jsonPath().getString("users.email").length());
        System.out.println(response.jsonPath().getString("users[2].email"));
	}
	
	@Test(priority = 1)
	public void createUser() 
	{
		  RestAssured.baseURI = "https://api.bsparksoftwaretechnologies.com"; // Replace with your API base URL

	        Map<String, Object> jsonPayload = new HashMap<>();
	        jsonPayload.put("name", "Shivya");
	        jsonPayload.put("email", "shiv@bspark.com");
	        jsonPayload.put("number", "654756768");

	        String payload= "{\r\n"
	        		+ "  \"name\": \"Shivya\",\r\n"
	        		+ "  \"email\": \"shivya@example.com\",\r\n"
	        		+ "  \"number\": \"6895743954\"\r\n"
	        		+ "}";
	        Response response = RestAssured.given()
	                .contentType(ContentType.JSON)
	                .body(payload) // Use the Map directly
	                .when()
	                .post("/api/users"); // Replace with your API endpoint

	        response.then().statusCode(201); // Assert status code (e.g., 201 Created)
	        
	        System.out.println(response.asPrettyString());
	        
	}
}
