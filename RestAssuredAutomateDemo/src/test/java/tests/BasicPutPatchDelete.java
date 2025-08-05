package tests;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class BasicPutPatchDelete {

	//1. Put test Json Object and put request
	//2. Patch test,
	//3. Delete Test
	
	@Test
	public void testPut() {
		
		JSONObject request = new JSONObject();
		request.put("name", "Tom");
		request.put("job", "SDET");
		
		baseURI = "https://reqres.in";
		
		given()
			.header("x-api-key","reqres-free-v1")
			.header("ContentType", "application/json")
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(request.toJSONString())
		.when()
			.put("/api/users/2")
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
	@Test
	public void testPatch() {
		
		JSONObject request = new JSONObject();
		baseURI = "https://reqres.in";
		
		request.put("name", "T");
		request.put("job", "Automation");
		
		given()
			.header("x-api-key","reqres-free-v1")
			.header("ContentType","application/json")
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(request.toJSONString())
		.when()
			.patch("/api/users/2")
		.then()
			.statusCode(200)
			.log().all();
			
		
	}
	
	@Test
	public void testDelete() {
		
		baseURI = "https://reqres.in";
		
		given()
			.header("x-api-key", "reqres-free-v1")
		.when()
			.delete("/api/users/2")
		.then()
			.statusCode(204)
			.log().all();
		
	}
	
	
	
	
}
