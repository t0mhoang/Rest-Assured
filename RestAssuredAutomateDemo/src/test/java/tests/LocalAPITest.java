package tests;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

//**********before this test... download the "node.js" first if we dont have yet.
// Open command prompt "cmd" OR gitbash then "node -v" OR "npm -v" to check if system has... if not just download "node.js"
// Then go to "https://github.com/typicode/json-server" and follow the directions... until you get to "usage"
// Create the file as it says (file name db as JSON file), check your command prompt or gitbash current location and import your "db.json" into that location...
// Then depending on if you're using command prompt ( json-server --watch db.json ) OR gitbash can use same code else ( npm json-server db.json )
// now good to go on your browser
public class LocalAPITest {
	
	@Test
	public void get() {
		
		baseURI = "http://localhost:3000";
		
		given()
			.get("/users")
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
	//adding another user
//	@Test
	public void post() {
		
		JSONObject request = new JSONObject();
		
		request.put("firstName", "Thomas");
		request.put("lastName", "Hoang");
		request.put("subjectId", 1);
		
		baseURI = "http://localhost:3000";
		
		given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(request.toJSONString())
		.when()
			.post("/users")
		.then()
			.statusCode(201)
			.log().all();
			
		
	}
	
	//now we're updating our post request.. w put 
//	@Test
	public void put() {
		
		JSONObject request = new JSONObject();
		
		request.put("firstName", "T");
		request.put("lastName", "Hoang");
		request.put("subjectId", 2);
		
		baseURI = "http://localhost:3000";
		
		given()
			.accept(ContentType.JSON)
			.contentType(ContentType.JSON)
			.body(request.toJSONString())
		.when()
			.put("/users/4")
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
	//now we'll update the firstName only for users/4, without worrying about rest of section removed
//	@Test
	public void patch() {
		JSONObject request = new JSONObject();
		request.put("firstName", "Thomas");
		baseURI = "http://localhost:3000";
		
		given()
			.accept(ContentType.JSON)
			.contentType(ContentType.JSON)
			.body(request.toJSONString())
		.when()
			.patch("/users/4")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//now we'll just remove user number 4 all together.
//	@Test
	public void delete() {
		
		baseURI = "http://localhost:3000";
		
		given()
			.delete("/users/4")
		.then()
			.statusCode(200)
			.log().all();
		
	}
	

}
