package com.ibm.climate;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import groovy.json.JsonBuilder;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.internal.path.json.mapping.JsonObjectDeserializer;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssured1 {
	
	
  @Test
  public static void f() {
	  RestAssured.baseURI="https://demoqa.com/utilities/weather/city";
	  
	  
	  RequestSpecification httpsreq =RestAssured.given();
	  //by default the method is set to get if you want to change the get to put post etc then u need to use METHOD.post or METHOD.put
	  Response res=httpsreq.get("/kolkata");
	  
	  int ac=res.getStatusCode();
	  System.out.println(res.getTime());
	  System.out.println(res.prettyPrint());
	  System.out.println(res.body());
	  System.out.println(res.asString());
	  System.out.println(res.statusLine());
	  
	  Headers h=res.getHeaders();
	  
	  for(Header hh:h) {
		  
		  System.out.println(hh.getName()+"          "+hh.getValue());
		  
	  }
	  
	  String s=res.asPrettyString();
	  boolean b=s.contains("kolkata");
	  
	  JsonPath jp=res.jsonPath();
	  String ss=jp.get("City");
	  System.out.println(ss);
	  Assert.assertEquals(b,true);
	  Assert.assertEquals(ss,"kolkata");
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  Assert.assertEquals(ac,200);
	 // RestAssured.get("/)
	  
  }
  
  @Test
  public void g() {
	  RestAssured.baseURI="https://samples.openweathermap.org/data/2.5/";
	  RequestSpecification httpsreq =RestAssured.given();
	  //by default the method is set to get if you want to change the get to put post etc then u need to use METHOD.post or METHOD.put
	  Response res=httpsreq.queryParam("q","London,uk").queryParam("appid", "2b1fd2d7f77ccf1b7de9b441571b39b8").get("/weather");
	  
	  System.out.println(res.asPrettyString());
	  System.out.println(res.statusCode());
	  JsonPath jsp=res.jsonPath();
	  String sss=jsp.getString("main.temp");
	  System.out.println(sss);
	  
	  
	  
	  
  }
  @Test(dependsOnMethods = {"g"})
  public void post() {
	  RestAssured.baseURI="http://localhost:3000"; 
	
	 Map<String,String> ma=new HashMap<>();
	 ma.put("id","1101");
	 ma.put("name","maity");
	 ma.put("price", "1002");
	 
	 
	 RestAssured.given().contentType(ContentType.JSON).body(ma).when().post("/stocks").then().assertThat().statusCode(201);
	 
	 
	 
	 System.out.println("after the changes are done  method post");
	 
	  RestAssured.given().when().get("/stocks/1101").then().log().body();
	 
	 
	// RestAssured.given().header("Content-Type", "application/json").body(mpa).when().post("/register").then().statusCode(200).log().body(); 
	 
	 
	 
	  
	  
	  
	  
  }
  
  @Test(dependsOnMethods = {"post"})
  public void get() {
	  RestAssured.baseURI="http://localhost:3000"; 
	  
	  System.out.println("method get");
	  
	  RestAssured.given().when().get("/stocks").then().log().body();
	  
	  
	  
	  
  }
  
  @Test(dependsOnMethods = {"get"})
  public void patch() {
	  RestAssured.baseURI="http://localhost:3000"; 
	  
	  
	  Map<String,String> putmap=new HashMap<String,String>();
	  putmap.put("id","110");
		 putmap.put("name","abhijit");
		 putmap.put("price", "2000");
	  
	  
	  RestAssured.given().contentType(ContentType.JSON).body(putmap).when().patch("/stocks/110").then().assertThat().statusCode(200).log().body();
	  
	  System.out.println("after the changes are done pach");
		 
	  RestAssured.given().when().get("/stocks/1").then().log().body();
	  
  }
  
  @Test(dependsOnMethods = {"patch"})
  public void put() {
	  RestAssured.baseURI="http://localhost:3000"; 
	  
	  
	  Map<String,String> putmap=new HashMap<String,String>();
	  putmap.put("id","110");
		 putmap.put("name","abhijit_kalo");
		 putmap.put("price", "000");
	  
	  
	  RestAssured.given().contentType(ContentType.JSON).body(putmap).when().put("/stocks/1").then().assertThat().statusCode(200);
	  System.out.println("after the changes are done put");
		 
	  RestAssured.given().when().get("/stocks/11").then().log().body();
	  
  }
  
  
  
  @Test(dependsOnMethods = {"put"})
  public void delete() {
	  RestAssured.baseURI="http://localhost:3000"; 
	 
	 
	  RestAssured.given().when().put("/stocks/1").then().log().body();
	  
	  System.out.println("after the changes are done  delete");
		 
	  RestAssured.given().when().get("/stocks/110").then().log().body();
	  
  }
  
  
}
