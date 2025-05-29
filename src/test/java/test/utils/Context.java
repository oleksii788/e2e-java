package test.utils;

import io.cucumber.java.Scenario;
import io.restassured.response.Response;
import test.restApi.domain.Product;

import java.util.List;

public class Context {
    public Response response;
    public String baseUrl;
    public List<Product> productList;
}
