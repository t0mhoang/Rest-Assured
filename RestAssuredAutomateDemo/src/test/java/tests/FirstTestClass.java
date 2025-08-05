package tests;



//must import these statically to get started
import static io.restassured.RestAssured.*;
//import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class FirstTestClass {
	
	@Test
	public void basicResponseNegativeTest() {
		
		Response response = get("https://reqres.in/api/users?page=2");
		
		System.out.println(response.getStatusCode());
		System.out.println(response.getTime());
		System.out.println(response.getBody().asString());
		System.out.println(response.getStatusLine());
		System.out.println(response.getHeader("content-type"));
		
		int statusCode = response.getStatusCode();
		
//		Assert.assertEquals(statusCode, 200, "This test will pass.. next line will fail");
		Assert.assertEquals(statusCode, 201, "The Status Code does NOT match my G");
	}
	
	@Test
	public void specifiedInfoTest() {
		
		baseURI = "https://reqres.in";
		
	//We can see direct list on any document we have.. but for this test purpose we'll print to see the data log
		given()
			.get("/api/users?page=2")
		.then()
			.statusCode(200)
			.log().all();
		
		//Log:
		
//		{
//		    "page": 2,
//		    "per_page": 6,
//		    "total": 12,
//		    "total_pages": 2,
//		    "data": [
//		        {
//		            "id": 7,
//		            "email": "michael.lawson@reqres.in",
//		            "first_name": "Michael",
//		            "last_name": "Lawson",
//		            "avatar": "https://reqres.in/img/faces/7-image.jpg"
//		        },
//		        {
//		            "id": 8,
//		            "email": "lindsay.ferguson@reqres.in",
//		            "first_name": "Lindsay",
//		            "last_name": "Ferguson",
//		            "avatar": "https://reqres.in/img/faces/8-image.jpg"
//		        },
//		        {
//		            "id": 9,
//		            "email": "tobias.funke@reqres.in",
//		            "first_name": "Tobias",
//		            "last_name": "Funke",
//		            "avatar": "https://reqres.in/img/faces/9-image.jpg"
//		        },
//		        {
//		            "id": 10,
//		            "email": "byron.fields@reqres.in",
//		            "first_name": "Byron",
//		            "last_name": "Fields",
//		            "avatar": "https://reqres.in/img/faces/10-image.jpg"
//		        },
//		        {
//		            "id": 11,
//		            "email": "george.edwards@reqres.in",
//		            "first_name": "George",
//		            "last_name": "Edwards",
//		            "avatar": "https://reqres.in/img/faces/11-image.jpg"
//		        },
//		        {
//		            "id": 12,
//		            "email": "rachel.howell@reqres.in",
//		            "first_name": "Rachel",
//		            "last_name": "Howell",
//		            "avatar": "https://reqres.in/img/faces/12-image.jpg"
//		        }
//		    ],
//		    "support": {
//		        "url": "https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral",
//		        "text": "Tired of writing endless social media content? Let Content Caddy generate it for you."
//		    }
//		}
		
		
		//Verify ID: 9 is there...
		
		given()
			.get("/api/users?page=2")
		.then()
			.statusCode(200)
			.body("data[2].id", equalTo(9));
	}
	

}
