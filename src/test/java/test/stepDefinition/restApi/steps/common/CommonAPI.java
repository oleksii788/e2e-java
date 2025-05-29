package test.stepDefinition.restApi.steps.common;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import test.restApi.RestAssuredRequest;
import test.utils.Context;
import test.utils.Utils;

import static test.utils.Env.DEFAULT_REST_API_ENV;


public class CommonAPI extends Context {
    private final Context context;

    public CommonAPI(Context context) {
        this.context = context;
    }

    @Given("the base API URL is {string}")
    public void theBaseAPIURLIs(final String baseUrl) {
        context.baseUrl = DEFAULT_REST_API_ENV + baseUrl;
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(final int code) {
        context.response.then().statusCode(code);
    }


    @When("user send a GET request to {string}")
    public void userSendAGETRequestTo(final String path) {
        context.response = RestAssuredRequest.getResponse(context.baseUrl, path);
    }

    @When("user send a POST request to {string} with body")
    public void userSendAPOSTRequestToWithBody(final String path, final DataTable dataTable) {
        final String bodyData = Utils.generateBodyData(dataTable);
        context.response = RestAssuredRequest.postResponse(context.baseUrl, path, bodyData);
    }

}
