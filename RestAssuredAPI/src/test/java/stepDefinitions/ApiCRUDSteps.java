package stepDefinitions;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ApiCRUDSteps {
	Response res;
	String apiKey = "reqres-free-v1";

	@Given("I set the base URI to {string}")
	public void i_set_the_base_uri_to(String uri) {
		baseURI = uri;
	}

	@When("I send a GET request to endpoint {string}")
	public void i_send_a_get_request_to_endpoint(String endpoint) {
		res = given().header("x-api-key", apiKey).log().all().when().get(endpoint);
	}

	@When("I send a POST request to endpoint {string} with body:")
	public void i_send_a_post_request_to_endpoint_with_body(String endpoint, String body) {
		res = given().header("x-api-key", apiKey).contentType(ContentType.JSON).body(body).log().all().when()
				.post(endpoint);
	}

	@When("I send a PUT request to endpoint {string} with body:")
	public void i_send_a_put_request_to_endpoint_with_body(String endpoint, String body) {
		res = given().header("x-api-key", apiKey).contentType(ContentType.JSON).body(body).log().all().when()
				.put(endpoint);
	}

	@When("I send a DELETE request to endpoint {string}")
	public void i_send_a_delete_request_to_endpoint(String endpoint) {
		res = given().header("x-api-key", apiKey).log().all().when().delete(endpoint);
	}

	@Then("the response status code should be {int}")
	public void the_response_status_code_should_be(Integer statusCode) {
		res.then().log().all().statusCode(statusCode);
	}
}
