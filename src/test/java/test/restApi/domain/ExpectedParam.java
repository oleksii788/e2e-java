package test.restApi.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpectedParam {
    private String path;
    private String name;
    private Object value;
}
