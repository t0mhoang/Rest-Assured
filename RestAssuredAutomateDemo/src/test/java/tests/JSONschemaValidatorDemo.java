package tests;


import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.get;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import org.testng.annotations.Test;

public class JSONschemaValidatorDemo {
	
//went to "reqres.in" to use the Get Request schema... then converted using JSON schema validator
//right click target >> open target >> open class >> new txt doc >> paste converted schema >> save as JSON file name: "schema"
	
	@Test
	public void testGet() {
			
		baseURI = "https://reqres.in";
		
		//go to rest assured, under docs... go to usage guide >> JSON schema validation
		get("/api/users?page=2").then().assertThat().body(matchesJsonSchemaInClasspath("schema.json")).statusCode(200);
		//remember ctrl+shift+o will remove all unused imports
		
	}
	
}
