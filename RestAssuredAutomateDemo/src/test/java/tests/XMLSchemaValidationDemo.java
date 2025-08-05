package tests;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;


//Usually we'll have document for xml schema... but since we dont we'll just use the log we get from our project and convert it
//To XSD and add the file to our project manually
public class XMLSchemaValidationDemo {
	
	@Test
	public void validateSchema() throws IOException {
		
	baseURI = "http://www.dneonline.com";
	
	File file = new File("./SoapRequest/Add.xml");
	if(file.exists())
		System.out.println("  >> File Found! <<  ");
	
	FileInputStream fis = new FileInputStream(file);
	
	String requestBody = IOUtils.toString(fis, "UTF-8");
	
	
	given()
		.accept(ContentType.XML)
		.contentType("text/xml")
		.body(requestBody)
	.when()
		.post("/calculator.asmx")
	.then()
		.statusCode(200)
		.log().all()
	.and()
		.body("//*:AddResult.text()", equalTo("5"))
	.and()
		.assertThat().body(matchesXsdInClasspath("calculator.xsd"));
	}
}
