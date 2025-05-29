package test.stepDefinition.restApi.steps;

import io.cucumber.java.en.Then;
import test.restApi.domain.Product;
import test.restApi.domain.ProductCreate;
import test.utils.Context;

import static org.assertj.core.api.Assertions.*;

import java.util.List;


public class ProductSteps extends Context {
    private final Context context;

    public ProductSteps(Context context) {
        this.context = context;
    }

    @Then("the response should be a valid product JSON array")
    public void theResponseShouldBeAValidProductJSONArray() {
        List<Product> products = context.response
                .jsonPath()
                .getList(".", Product.class);

        assertThat(products)
                .as("should return at least one product")
                .isNotEmpty();

        // Store for later steps
        context.productList = products;
    }

    @Then("the response should be empty JSON array")
    public void theResponseShouldBeEmptyJSONArray() {
        List<Product> products = context.response
                .jsonPath()
                .getList(".", Product.class);

        assertThat(products)
                .as("should return empty list")
                .isEmpty();
    }

    @Then("the response should be a valid create product JSON object")
    public void theResponseShouldBeAValidCreateProductJSONObject() {
        ProductCreate productCreate = context.response.as(ProductCreate.class);

        assertThat(productCreate)
                .as("should return a valid product object")
                .isNotNull();

        assertThat(productCreate.getApplicationNumber())
                .as("applicationNumber must not be null")
                .isNotBlank();
        assertThat(productCreate.getSuccess())
                .as("success must be true")
                .isTrue();
        assertThat(productCreate.getErrorMessage())
                .as("errorMessage must be null")
                .isNull();
    }

    @Then("the response should be a invalid create product JSON object and error message {string}")
    public void theResponseShouldBeAInValidCreateProductJSONObject(final String errorMessage) {
        ProductCreate productCreate = context.response.as(ProductCreate.class);

        assertThat(productCreate)
                .as("should return a valid product object")
                .isNotNull();

        assertThat(productCreate.getApplicationNumber())
                .as("applicationNumber must be null")
                .isBlank();
        assertThat(productCreate.getSuccess())
                .as("success must be false")
                .isFalse();
        assertThat(productCreate.getErrorMessage())
                .as("errorMessage must be null")
                .isEqualToIgnoringWhitespace(errorMessage);
    }
}

