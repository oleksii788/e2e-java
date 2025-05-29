package test.restApi.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCreate {
    private Boolean success;
    private String errorMessage;
    private String applicationNumber;
}
