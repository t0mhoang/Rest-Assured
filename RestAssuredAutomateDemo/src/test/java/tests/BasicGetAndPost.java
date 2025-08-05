package tests;

import static io.restassured.RestAssured.*;
//import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class BasicGetAndPost {
	
//	@Test
	public void testGet() {
		
		baseURI = "https://reqres.in";
		
		//used JSON Path Finder to get xpath for verify specific values... first name: George and Rachel
		given()
			.header("x-api-key","reqres-free-v1")
			.get("/api/users?page=2")
		.then()
			.statusCode(200)
			.body("data[4].first_name", equalTo("George"))
			.body("data.first_name", hasItems("George", "Rachel"));
		
	}

	@Test
	public void testPost() {
		
		Map<String, Object> userData = new HashMap<String, Object>();
		
//		//we can do it this way...
//		map.put("name", "Tom");
//		map.put("job", "SDET");		
//		System.out.println(map);
		
		//OR WE CAN DO IT THIS WAY...
		
		JSONObject request = new JSONObject(userData);
		request.put("name", "Tom");
		request.put("job", "SDET");
		
//		System.out.println(request.toJSONString()); //just printed here so we can see it
		
		//Now lets get a successful post...
		baseURI = "https://reqres.in/api";
		
		given()
			.header("Content-Type", "application/json")
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(request.toJSONString())
			.header("x-api-key","reqres-free-v1")
		.when()
			.post("/users")
		.then()
			.statusCode(201)
			.log().all();
		
	}
	
}
