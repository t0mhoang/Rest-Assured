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

public class SOAPXMLrequest {
	
//	@Test
	public void validateSoapXml() throws IOException {
		//from Add SOAP 1.1 calculator
		baseURI = "http://www.dneonline.com";

		File file = new File("./SoapRequest/Add.xml");
		if(file.exists())
			System.out.println("  >> File Exists <<  ");
		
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
			.log().all();
		
		
		
	}
	@Test
	public void validateSoapXml2() throws IOException {
		//From Add SOAP 1.2 calculator
		baseURI = "http://www.dneonline.com";
		
		File file = new File("./SoapRequest/Add2.xml");
		if(file.exists())
			System.out.println("  >>File Found!<<");
		
		FileInputStream fis = new FileInputStream(file);
		
		String requestBody = IOUtils.toString(fis, "UTF-8");
		
		
		given()
			.accept(ContentType.XML)
			.contentType("application/soap+xml")
			.body(requestBody)
		.when()
			.post("/calculator.asmx")
		.then()
			.statusCode(200)
			.log().all()
		.and()//we're gonna check to make sure the AddResult is correct...
			.body("//*:AddResult.text()", equalTo("18")); 
		
	}

}
